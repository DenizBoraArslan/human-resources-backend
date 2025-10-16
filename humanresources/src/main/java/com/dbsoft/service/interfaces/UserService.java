package com.dbsoft.service.interfaces;

import com.dbsoft.dto.UserDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    Page<UserDTO> getAlUsers(Pageable pageable);

    UserDTO getUserById(Long id);

    UserDTO getUserByUsername(String username);

}
