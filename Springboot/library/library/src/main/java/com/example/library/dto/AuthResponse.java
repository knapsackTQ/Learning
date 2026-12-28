package com.example.library.dto;

public record AuthResponse(
        String accessToken,
        String tokenType,
        long expiresInMs
) {}