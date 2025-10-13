package com.dbsoft.dto;

import com.dbsoft.enums.Department;
import com.dbsoft.enums.Role;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public class EmployeeDTO {

    private Long user_id;

    private Long employee_id;

    private Role role;

    private Department department;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

}
