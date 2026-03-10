package com.example.college.service;

import com.example.college.model.User;
import com.example.college.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user) throws Exception {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new Exception("User already registered.");
        }
        return userRepository.save(user);  // Hibernate handles INSERT
    }

    public User loginUser(String email, String password) throws Exception {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new Exception("User not found."));
        if (!user.getPassword().equals(password)) {
            throw new Exception("Invalid credentials.");
        }
        return user;
    }
}