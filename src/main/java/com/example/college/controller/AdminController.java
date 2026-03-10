package com.example.college.controller;

import com.example.college.model.StudentApplication;
import com.example.college.repository.StudentApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {

    @Autowired
    private StudentApplicationRepository repository;

    // Get all applications
    @GetMapping("/applications")
    public List<StudentApplication> getApplications() {
        return repository.findAll();
    }

    // Approve / Reject application
    @PatchMapping("/application/{id}")
    public StudentApplication updateStatus(@PathVariable Long id, @RequestBody StudentApplication updated) {

        Optional<StudentApplication> optional = repository.findById(id);

        if (optional.isPresent()) {
            StudentApplication app = optional.get();
            app.setStatus(updated.getStatus());
            return repository.save(app);
        }

        return null;
    }
}