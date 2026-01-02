package com.example.tasktracker.serviceImpl;

import com.example.tasktracker.dto.request.UserRequestDto;
import com.example.tasktracker.dto.response.UserResponseDto;
import com.example.tasktracker.exception.ResourceNotFoundException;
import com.example.tasktracker.model.User;
import com.example.tasktracker.repository.TaskRepository;
import com.example.tasktracker.repository.UserRepository;
import com.example.tasktracker.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TaskRepository taskRepository;

    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        // Check if email already exists
        Optional<User> existingUser = userRepository.findByEmail(userRequestDto.getEmail());
        if (existingUser.isPresent()) {
            throw new ResourceNotFoundException("Email already exists: " + userRequestDto.getEmail());
        }
        
        User user = new User();
        BeanUtils.copyProperties(userRequestDto, user);
        user.setCreatedAt(LocalDateTime.now());
        User savedUser = userRepository.save(user);
        
        UserResponseDto responseDto = new UserResponseDto();
        BeanUtils.copyProperties(savedUser, responseDto);
        return responseDto;
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> {
                    UserResponseDto responseDto = new UserResponseDto();
                    BeanUtils.copyProperties(user, responseDto);
                    return responseDto;
                }).collect(Collectors.toList());
    }
    
    @Override
    public void deleteUser(String userId) {
        // 1Check user exists
        User user = userRepository.findById(userId)
                .orElseThrow(() -> 
                        new ResourceNotFoundException("User not found with id: " + userId));

        // Delete all tasks of this user (CASCADE STEP)
        taskRepository.deleteByUserId(userId);

        // Delete user
        userRepository.delete(user);
    }
}