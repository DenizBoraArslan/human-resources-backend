package com.dbsoft.service;

import com.dbsoft.dto.UserDTO;
import com.dbsoft.exception.BaseException;
import com.dbsoft.exception.ErrorMessage;
import com.dbsoft.exception.excepiton_enums.ExceptionEnums;
import com.dbsoft.mapper.UserMapper;
import com.dbsoft.model.User;
import com.dbsoft.repository.UserRepository;
import com.dbsoft.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;

    //post methods(register,login) in AuthService

    @Override
    public Page<UserDTO> getAlUsers(Pageable pageable) {
        Page<User> users = userRepository.findAll(pageable);
        return users.map(userMapper::toDTO);
    }

    @Override
    public UserDTO getUserById(Long id) {
        return userRepository.findById(id).map(userMapper::toDTO).orElseThrow(() -> new BaseException(new ErrorMessage(ExceptionEnums.USER_NOT_FOUND), HttpStatus.NOT_FOUND));
    }

    @Override
    public UserDTO getUserByUsername(String username) {
        return userRepository.findByUsername(username).map(userMapper::toDTO).orElseThrow(() -> new BaseException(new ErrorMessage(ExceptionEnums.USER_NOT_FOUND), HttpStatus.NOT_FOUND));
    }
}
