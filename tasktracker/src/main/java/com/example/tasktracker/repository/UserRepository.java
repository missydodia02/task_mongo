package com.example.tasktracker.repository;

import com.example.tasktracker.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {

    Optional<User> findByEmail(String email);//to creat new one check if it unique or not
}
