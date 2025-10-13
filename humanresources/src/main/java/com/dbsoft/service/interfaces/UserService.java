package com.dbsoft.service.interfaces;

import com.dbsoft.dto.UserDTO;
import com.dbsoft.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    Page<UserDTO> getAlUsers(Pageable pageable);

}
