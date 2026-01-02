package com.example.tasktracker.repository;

import com.example.tasktracker.dto.response.UserTaskCountResponseDto;
import com.example.tasktracker.enums.TaskStatus;
import com.example.tasktracker.model.Task;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TaskRepository extends MongoRepository<Task, String> {

    List<Task> findByUserId(String userId);

    List<Task> findByStatus(TaskStatus status);
    
    // Cascade delete method
    void deleteByUserId(String userId);

    @Aggregation(pipeline = {
            "{ $group: { _id: '$userId', totalTasks: { $sum: 1 } } }",
            "{ $project: { userId: '$_id', totalTasks: 1, _id: 0 } }"
    })
    List<UserTaskCountResponseDto> getUserWiseTaskCount();
}
