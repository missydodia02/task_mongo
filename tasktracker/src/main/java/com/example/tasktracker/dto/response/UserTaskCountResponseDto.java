package com.example.tasktracker.dto.response;

import lombok.Data;

@Data
public class UserTaskCountResponseDto {

    private String userId; //_id from aggregation will map here
    private long totalTasks;
}