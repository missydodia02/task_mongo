package com.example.tasktracker.service;

import com.example.tasktracker.dto.response.UserTaskCountResponseDto;
import com.example.tasktracker.dto.request.TaskRequestDto;
import com.example.tasktracker.dto.response.TaskResponseDto;

import java.util.List;

public interface TaskService {
    TaskResponseDto createTask(TaskRequestDto taskRequestDto);
    List<TaskResponseDto> getAllTasks();
    List<TaskResponseDto> getTasksByUserId(String userId);
    void deleteTask(String id);
    
    //Aggregation API
    List<UserTaskCountResponseDto> getUserWiseTaskCount();
}