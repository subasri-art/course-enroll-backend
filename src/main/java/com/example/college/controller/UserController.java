package com.example.college.controller;

import com.example.college.model.User;
import com.example.college.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")  // React frontend
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) throws Exception {
        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) throws Exception {
        return userService.loginUser(user.getEmail(), user.getPassword());
    }
}