package com.example.DocMind_backend.dto;

public record LoginResponse(
        String accessToken,
        UserDto user
) {
}



