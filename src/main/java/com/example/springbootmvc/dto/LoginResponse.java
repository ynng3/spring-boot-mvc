package com.example.springbootmvc.dto;

public record LoginResponse(
        boolean success,
        String message,
        Long userId,
        String username
) {
    public static LoginResponse success(Long userId, String username) {
        return new LoginResponse(true, "Login successful.", userId, username);
    }

    public static LoginResponse fail(String message) {
        return new LoginResponse(false, message, null, null);
    }
}
