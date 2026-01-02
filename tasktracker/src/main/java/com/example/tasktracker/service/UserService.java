package com.example.tasktracker.service;

import com.example.tasktracker.dto.request.UserRequestDto;
import com.example.tasktracker.dto.response.UserResponseDto;

import java.util.List;

public interface UserService {
    UserResponseDto createUser(UserRequestDto userRequestDto);
    List<UserResponseDto> getAllUsers();
    void deleteUser(String userId);
}