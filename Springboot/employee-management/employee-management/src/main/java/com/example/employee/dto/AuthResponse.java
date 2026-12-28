package com.example.employee.dto;

public record AuthResponse(
        String accessToken,
        String tokenType,
        long expiresInMs
) {}
