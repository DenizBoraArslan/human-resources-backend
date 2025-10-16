package com.dbsoft.dto;

import com.dbsoft.enums.Department;
import com.dbsoft.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {


    private Long user_id;

    private Long employee_id;

    @NotNull(message = "role must not be null")
    private Role role;

    @NotNull(message = "department must not be null")
    private Department department;

    @NotNull(message = "firstName must not be null")
    private String firstName;

    @NotNull(message = "lastName must not be null")
    private String lastName;

    @Email
    @NotNull(message = "email must not be null")
    private String email;

    @Pattern(
            regexp = "^ 5\\d{2} \\d{3} \\d{2} \\d{2}$",
            message = "Telephone number must this format : +90 5XX XXX XX XX"
    )
    private String phoneNumber;

}
