package com.dbsoft.mapper;

import com.dbsoft.dto.UserDTO;
import com.dbsoft.enums.Role;
import com.dbsoft.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.data.domain.PageImpl;

import java.util.List;

@Component
public class UserMapper {

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User toEntity(UserDTO userDTO) {

        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setRole(Role.EMPLOYEE);
        return user;
    }

    public UserDTO toDTO(User user) {

        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        userDTO.setPassword(user.getPassword());
        return userDTO;
    }

    public Page<UserDTO> toDTO(List<User> users) {
        List<UserDTO> userDTOs = users.stream()
                .map(this::toDTO)
                .toList();
        return new PageImpl<>(userDTOs);
    }

}
