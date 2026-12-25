package com.example.DocMind_backend.dto;


public record RegisterUserRequest(
        String username,
        String email,
        String password
) {
}

