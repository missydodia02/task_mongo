package com.example.tasktracker.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponseDto {

    private String id;
    private String name;
    private String email;
    private LocalDateTime createdAt;
}
