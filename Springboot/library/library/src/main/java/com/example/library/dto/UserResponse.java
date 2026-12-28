package com.example.library.dto;

import com.example.library.entity.Role;

public record UserResponse(
        Long id,
        String fullName,
        String email,
        Role role
) {}
