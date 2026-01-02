package com.example.tasktracker.dto.response;

import com.example.tasktracker.enums.TaskStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskResponseDto {

    private String id;
    private String title;
    private String description;
    private TaskStatus status;
    private String userId;
    private LocalDateTime createdAt;
}
