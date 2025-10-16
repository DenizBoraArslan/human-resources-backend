package com.dbsoft.service.interfaces;

import com.dbsoft.dto.EmployeeDTO;
import com.dbsoft.enums.Department;
import com.dbsoft.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface EmployeeService {


    Optional<EmployeeDTO> getEmployeeById(Long id);

    Page<EmployeeDTO> getEmployeeByParameter(String name, String lastname, String email, String phoneNumber, Department department, Role role, Long userId,Pageable pageable);

    EmployeeDTO saveEmployee(EmployeeDTO employeeDTO);

    EmployeeDTO updateEmployee(EmployeeDTO employeeDTO);

    EmployeeDTO deleteEmployee(Long id);


}
