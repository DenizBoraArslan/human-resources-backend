package com.dbsoft.controller;

import com.dbsoft.dto.EmployeeDTO;
import com.dbsoft.enums.Department;
import com.dbsoft.enums.Role;
import com.dbsoft.service.interfaces.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/searchEmployees")
    public ResponseEntity<Page<EmployeeDTO>> getEmployeeByParameter(@RequestParam(required = false) String name,
                                                                    @RequestParam(required = false) String lastname,
                                                                    @RequestParam(required = false) String email,
                                                                    @RequestParam(required = false) String phoneNumber,
                                                                    @RequestParam(required = false) Department department,
                                                                    @RequestParam(required = false) Role role,
                                                                    @RequestParam(required = false) Long userId,
                                                                    @ParameterObject @PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable) {

        return ResponseEntity.ok(employeeService.getEmployeeByParameter(name, lastname, email, phoneNumber, department, role, userId,pageable)) ;

    }

    @PutMapping("/updateEmployee")
    public ResponseEntity<EmployeeDTO> updateEmployee(@RequestBody @Valid    EmployeeDTO employeeDTO) {

        return ResponseEntity.ok(employeeService.updateEmployee(employeeDTO)) ;

    }

    @DeleteMapping("deleteEmployee")
    public ResponseEntity<EmployeeDTO> deleteEmployee(@RequestParam Long id) {
        return ResponseEntity.ok(employeeService.deleteEmployee(id));
    }

}
