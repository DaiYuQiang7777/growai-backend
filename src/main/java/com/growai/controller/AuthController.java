package com.growai.controller;

import com.growai.common.Result;
import com.growai.dto.UserRegisterRequest;
import com.growai.dto.UserLoginRequest;
import com.growai.dto.JwtResponse;
import com.growai.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
@Validated
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result<?> register(@Valid @RequestBody UserRegisterRequest registerRequest) {
        return Result.success(userService.register(registerRequest));
    }

    @PostMapping("/login")
    public Result<JwtResponse> login(@Valid @RequestBody UserLoginRequest loginRequest) {
        JwtResponse response = userService.login(loginRequest);
        return Result.success(response);
    }

    @PostMapping("/logout")
    public Result<?> logout() {
        // JWT 是无状态的，通常在客户端删除 token 即可
        // 这里可以添加一些清理操作，如记录登出时间等
        return Result.success("登出成功");
    }
}