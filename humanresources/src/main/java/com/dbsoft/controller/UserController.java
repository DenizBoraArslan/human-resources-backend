package com.dbsoft.controller;

import com.dbsoft.dto.PageResponse;
import com.dbsoft.dto.UserDTO;
import com.dbsoft.exception.BaseException;
import com.dbsoft.exception.ErrorMessage;
import com.dbsoft.exception.excepiton_enums.ExceptionEnums;
import com.dbsoft.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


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
    public UserDTO getUserById(@PathVariable Long id) {
        return userService.getUserById(id).orElseThrow(() -> new BaseException(new ErrorMessage(ExceptionEnums.USER_NOT_FOUND), HttpStatus.NOT_FOUND));
    }

    @GetMapping("/getByUsername/{username}")
    public UserDTO getUserByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username).orElseThrow(() -> new BaseException(new ErrorMessage(ExceptionEnums.USER_NOT_FOUND), HttpStatus.NOT_FOUND));
    }


}
