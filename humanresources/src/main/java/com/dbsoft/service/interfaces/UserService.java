package com.dbsoft.service.interfaces;

import com.dbsoft.dto.UserDTO;
import com.dbsoft.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserService {

    Page<UserDTO> getAlUsers(Pageable pageable);

    Optional<UserDTO> getUserById(Long id);

    Optional<UserDTO> getUserByUsername(String username);

}
