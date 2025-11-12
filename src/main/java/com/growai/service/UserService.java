package com.growai.service;

import com.growai.dto.UserRegisterRequest;
import com.growai.dto.UserLoginRequest;
import com.growai.dto.JwtResponse;
import com.growai.dto.UserResponse;

public interface UserService {
    UserResponse register(UserRegisterRequest registerRequest);
    
    JwtResponse login(UserLoginRequest loginRequest);
    
    UserResponse getUserById(Long userId);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
}