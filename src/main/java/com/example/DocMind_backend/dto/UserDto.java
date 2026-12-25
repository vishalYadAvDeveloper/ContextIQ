package com.example.DocMind_backend.dto;


import com.example.DocMind_backend.Entity.Role;

public record UserDto(
        Long id,
        String username,
        String email,
        Role role
) {
}


