package com.example.college.controller;

import com.example.college.model.StudentApplication;
import com.example.college.repository.StudentApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
public class StudentController {

    @Autowired
    private StudentApplicationRepository repository;

    // Register a new student
    @PostMapping("/register")
    public StudentApplication registerStudent(@RequestBody StudentApplication student) {
        student.setStatus("Pending"); // default status
        return repository.save(student); // save to DB
    }

    // Get all students (for Admin page)
    @GetMapping
    public List<StudentApplication> getAllStudents() {
        return repository.findAll();
    }

    // Update status (Approve/Reject)
    @PutMapping("/{id}/status")
    public StudentApplication updateStatus(@PathVariable Long id, @RequestParam String action) {
        StudentApplication app = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        app.setStatus(action);
        return repository.save(app);
    }
    @GetMapping("/{id}")
    public StudentApplication getStudentById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    }

    // Get student by email (CheckStatus page)
    @GetMapping("/email")
    public StudentApplication getByEmail(@RequestParam String email) {
        return repository.findAll().stream()
                .filter(s -> s.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }


}