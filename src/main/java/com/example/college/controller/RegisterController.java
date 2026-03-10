package com.example.college.controller;

import com.example.college.model.Register;
import com.example.college.repository.RegisterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class RegisterController {

    @Autowired
    private RegisterRepository registerRepository;

    @PostMapping("/register")
    public Register registerUser(@RequestBody Register register) {
        return registerRepository.save(register);
    }
}