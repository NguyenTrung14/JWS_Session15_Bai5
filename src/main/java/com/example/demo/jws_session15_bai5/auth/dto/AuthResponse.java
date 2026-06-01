package com.example.demo.jws_session15_bai5.auth.dto;

public record AuthResponse(boolean success, String message, String username) {

    public static AuthResponse success(String message, String username) {
        return new AuthResponse(true, message, username);
    }

    public static AuthResponse failure(String message) {
        return new AuthResponse(false, message, null);
    }
}
