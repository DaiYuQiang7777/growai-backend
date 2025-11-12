package com.growai.dto;

import lombok.Data;

@Data
public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private Long userId;
    private String username;
    
    public JwtResponse(String accessToken, Long userId, String username) {
        this.token = accessToken;
        this.userId = userId;
        this.username = username;
    }
}