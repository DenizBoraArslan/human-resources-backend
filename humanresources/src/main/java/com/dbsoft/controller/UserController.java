package com.dbsoft.controller;

import com.dbsoft.dto.PageResponse;
import com.dbsoft.dto.UserDTO;
import com.dbsoft.service.interfaces.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/getAllUsers")
    public ResponseEntity<PageResponse<UserDTO>> getAllUsers(@ParameterObject @PageableDefault(page = 0, size = 10, sort = {"id"}) Pageable pageable) {

        Page<UserDTO> userPage = userService.getAlUsers(pageable);

        return ResponseEntity.ok(new PageResponse<>(userPage));

    }

    @GetMapping("/getUserById/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id)) ;
    }

    @GetMapping("/getByUsername/{username}" )
    public ResponseEntity<UserDTO> getUserByUsername(@Valid @PathVariable String username) {
        return ResponseEntity.ok(userService.getUserByUsername(username)) ;
    }


}
