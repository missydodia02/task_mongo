package com.example.tasktracker.dto.request;

import com.example.tasktracker.enums.TaskStatus;
import lombok.Data;

@Data
public class TaskRequestDto {
    private String title;
    private String description;
    private TaskStatus status;
    private String userId;
}