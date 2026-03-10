package com.example.college.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.college.model.StudentApplication;
import com.example.college.repository.StudentApplicationRepository;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class StudentApplicationController {

    @Autowired
    private StudentApplicationRepository repository;

    @GetMapping
    public List<StudentApplication> getAllApplications() {
        return repository.findAll();
    }

    @PutMapping("/{id}/{status}")
    public StudentApplication updateStatus(@PathVariable Long id, @PathVariable String status) {

        StudentApplication app = repository.findById(id).orElse(null);

        if(app != null) {
            app.setStatus(status);
            return repository.save(app);
        }

        return null;
    }
}