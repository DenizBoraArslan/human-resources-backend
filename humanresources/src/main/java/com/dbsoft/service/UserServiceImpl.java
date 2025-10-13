package com.dbsoft.service;

import com.dbsoft.dto.UserDTO;
import com.dbsoft.mapper.UserMapper;
import com.dbsoft.model.User;
import com.dbsoft.repository.UserRepository;
import com.dbsoft.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;

    @Override
    public Page<UserDTO> getAlUsers(Pageable pageable) {
        Page<User> users = userRepository.findAll(pageable);
        return users.map(userMapper::toDTO);
    }
}
