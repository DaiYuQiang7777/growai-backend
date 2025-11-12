package com.growai.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.AnonymousAuthenticationToken;

import java.security.Principal;

public class SecurityUtil {

    public static Long getCurrentUserId(Principal principal) {
        if (principal == null) {
            throw new RuntimeException("用户未认证");
        }
        
        // 如果是字符串类型的 principal（如 JWT token 解析后的），则解析为用户ID
        if (principal instanceof org.springframework.security.core.userdetails.User) {
            org.springframework.security.core.userdetails.User user = 
                (org.springframework.security.core.userdetails.User) principal;
            // 这里需要从 username 或其他方式获取用户ID
            // 通常会在 JWT token 中直接存储用户ID
            throw new RuntimeException("需要从 JWT token 中获取用户ID");
        } else {
            // 假设 principal 的名称就是用户ID（在 JWT 情况下，subject 通常是用户ID）
            try {
                return Long.parseLong(principal.getName());
            } catch (NumberFormatException e) {
                throw new RuntimeException("无法解析用户ID");
            }
        }
    }
}