package com.dbsoft.service;

import com.dbsoft.dto.EmployeeDTO;
import com.dbsoft.dto.UserDTO;
import com.dbsoft.enums.Department;
import com.dbsoft.enums.Role;
import com.dbsoft.exception.BaseException;
import com.dbsoft.exception.ErrorMessage;
import com.dbsoft.exception.excepiton_enums.ExceptionEnums;
import com.dbsoft.mapper.EmployeeMapper;
import com.dbsoft.model.Employee;
import com.dbsoft.model.User;
import com.dbsoft.repository.IEmployeeRepository;
import com.dbsoft.service.interfaces.EmployeeService;
import com.dbsoft.utils.EmployeeSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final IEmployeeRepository employeeRepository;

    @Override
    public Optional<EmployeeDTO> getEmployeeById(Long id) {

        return employeeRepository.findById(id).map(EmployeeMapper::toDTO);
    }

    @Override
    public Page<EmployeeDTO> getEmployeeByParameter(String name, String lastname, String email, String phoneNumber, Department department, Role role,Long userId ,Pageable pageable) {

        Specification<Employee> specification= EmployeeSpecification.filter(name, lastname, email, phoneNumber, department, role,userId);
        Page<Employee> employees = employeeRepository.findAll(specification, pageable);

        return employees.map(EmployeeMapper::toDTO);
    }

    @Override
    public EmployeeDTO saveEmployee(EmployeeDTO employeeDTO) {

        Employee employee = EmployeeMapper.toEntity(employeeDTO);
        employee = employeeRepository.save(employee);

        return EmployeeMapper.toDTO(employee);
    }

    @Override
    public EmployeeDTO updateEmployee(EmployeeDTO employeeDTO) {

        Employee employee = employeeRepository.findById(employeeDTO.getEmployee_id()).orElseThrow(() -> new BaseException(new ErrorMessage(ExceptionEnums.EMPLOYEE_NOT_FOUND), HttpStatus.NOT_FOUND));
        employee.setFirstName(employeeDTO.getFirstName());
        employee.setLastName(employeeDTO.getLastName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setPhoneNumber(employeeDTO.getPhoneNumber());
        employee.setDepartment(employeeDTO.getDepartment());
        employee.setRole(employeeDTO.getRole());
        employee = employeeRepository.save(employee);
        return EmployeeMapper.toDTO(employee);
    }

    @Override
    public EmployeeDTO deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new BaseException(new ErrorMessage(ExceptionEnums.EMPLOYEE_NOT_FOUND), HttpStatus.NOT_FOUND));
        employeeRepository.delete(employee);

        return EmployeeMapper.toDTO(employee);
    }


}
