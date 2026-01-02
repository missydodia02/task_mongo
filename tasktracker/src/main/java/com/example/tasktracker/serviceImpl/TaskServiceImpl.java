package com.example.tasktracker.serviceImpl;

import com.example.tasktracker.dto.request.TaskRequestDto;
import com.example.tasktracker.dto.response.TaskResponseDto;
import com.example.tasktracker.dto.response.UserTaskCountResponseDto;
import com.example.tasktracker.exception.ResourceNotFoundException;
import com.example.tasktracker.model.Task;
import com.example.tasktracker.repository.TaskRepository;
import com.example.tasktracker.repository.UserRepository;
import com.example.tasktracker.service.TaskService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private UserRepository userRepository;

    @Override
    public TaskResponseDto createTask(TaskRequestDto taskRequestDto) {
        // Validate user exists
        userRepository.findById(taskRequestDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        Task task = new Task();
        BeanUtils.copyProperties(taskRequestDto, task);
        task.setCreatedAt(LocalDateTime.now());
        Task savedTask = taskRepository.save(task);
        
        TaskResponseDto responseDto = new TaskResponseDto();
        BeanUtils.copyProperties(savedTask, responseDto);
        return responseDto;
    }

    @Override
    public List<TaskResponseDto> getAllTasks() {
        return taskRepository.findAll().stream()
                .map(task -> {
                    TaskResponseDto responseDto = new TaskResponseDto();
                    BeanUtils.copyProperties(task, responseDto);
                    return responseDto;
                }).collect(Collectors.toList());
    }

    @Override
    public List<TaskResponseDto> getTasksByUserId(String userId) {
        // Validate user exists
        userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        return taskRepository.findByUserId(userId).stream()
                .map(task -> {
                    TaskResponseDto responseDto = new TaskResponseDto();
                    BeanUtils.copyProperties(task, responseDto);
                    return responseDto;
                }).collect(Collectors.toList());
    }

    @Override
    public void deleteTask(String taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        
        taskRepository.deleteById(taskId);
    }
    
    // Aggregation logic
    @Override
    public List<UserTaskCountResponseDto> getUserWiseTaskCount() {
        return taskRepository.getUserWiseTaskCount();
    }
}