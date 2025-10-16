package com.dbsoft.mapper;

import com.dbsoft.dto.EmployeeDTO;
import com.dbsoft.model.Employee;

public class EmployeeMapper {

    public static EmployeeDTO toDTO(Employee employee) {

        EmployeeDTO employeeDTO=new EmployeeDTO();
        employeeDTO.setEmployee_id(employee.getId());
        employeeDTO.setFirstName(employee.getFirstName());
        employeeDTO.setLastName(employee.getLastName());
        employeeDTO.setEmail(employee.getEmail());
        employeeDTO.setPhoneNumber(employee.getPhoneNumber());
        employeeDTO.setDepartment(employee.getDepartment());
        employeeDTO.setRole(employee.getRole());
        employeeDTO.setUser_id(employee.getUser().getId());

        return employeeDTO;

    }

    public static Employee toEntity(EmployeeDTO employeeDTO) {

        Employee employee=new Employee();
        employee.setId(employeeDTO.getEmployee_id());
        employee.setFirstName(employeeDTO.getFirstName());
        employee.setLastName(employeeDTO.getLastName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setPhoneNumber(employeeDTO.getPhoneNumber());
        employee.setDepartment(employeeDTO.getDepartment());
        employee.setRole(employeeDTO.getRole());

        return employee;
    }

}
