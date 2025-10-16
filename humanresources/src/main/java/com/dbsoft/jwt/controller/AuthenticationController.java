package com.dbsoft.jwt.controller;

import com.dbsoft.dto.LoginRequest;
import com.dbsoft.dto.LoginResponse;
import com.dbsoft.dto.UserDTO;
import com.dbsoft.enums.Role;
import com.dbsoft.exception.BaseException;
import com.dbsoft.exception.ErrorMessage;
import com.dbsoft.exception.excepiton_enums.ExceptionEnums;
import com.dbsoft.jwt.service.JwtService;
import com.dbsoft.mapper.UserMapper;
import com.dbsoft.model.Employee;
import com.dbsoft.model.User;
import com.dbsoft.repository.IEmployeeRepository;
import com.dbsoft.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final UserMapper userMapper;
    private final IEmployeeRepository employeeRepository;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid UserDTO loginRequest) {

        final UserDetails user = userRepository.findByUsername(loginRequest.getUsername()).orElseThrow(
                () -> new BaseException(
                        new ErrorMessage(ExceptionEnums.USER_NOT_FOUND),
                        HttpStatus.NOT_FOUND
                )
        );
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
            );
        } catch (Exception e) {
            throw new BaseException(
                    new ErrorMessage(ExceptionEnums.INVALID_USERNAME_OR_PASSWORD),
                    HttpStatus.UNAUTHORIZED
            );
        }

        final String jwt = jwtService.generateToken(user);
        return ResponseEntity.ok(new LoginResponse(jwt));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid UserDTO request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BaseException(
                    new ErrorMessage(ExceptionEnums.USERNAME_ALREADY_EXIST),
                    HttpStatus.BAD_REQUEST
            );
        }
        User user =userMapper.toEntity(request);
        userRepository.save(user);

        Employee employee =new Employee();
        employee.setUser(user);
        employeeRepository.save(employee);

        return ResponseEntity.ok("user successfully registered");
    }


}
