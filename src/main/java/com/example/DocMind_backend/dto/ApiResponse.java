package com.example.DocMind_backend.dto;


import lombok.*;

import java.time.LocalDateTime;


@Data
@Builder
public class ApiResponse<T> {
    private  Boolean success;
    private String message;
    private T data;
    private LocalDateTime timestamp;
}
