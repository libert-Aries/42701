package com.lab.service;

import com.lab.dto.LoginDTO;
import com.lab.dto.RegisterDTO;
import com.lab.entity.User;
import java.util.Map;

public interface UserService {
    
    Map<String, Object> login(LoginDTO loginDTO);
    
    User register(RegisterDTO registerDTO);
    
    User getByUsername(String username);
}
