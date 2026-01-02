package com.example.tasktracker.dto.response;

import lombok.Data;

@Data
public class UserTaskCountResponseDto {

    // _id from aggregation will map here
    private String userId;

    private long totalTasks;
}