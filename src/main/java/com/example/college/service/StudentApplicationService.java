package com.example.college.service;

import com.example.college.model.StudentApplication;
import com.example.college.repository.StudentApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentApplicationService {

    private final StudentApplicationRepository repository;

    public StudentApplicationService(StudentApplicationRepository repository) {
        this.repository = repository;
    }

    public StudentApplication saveApplication(StudentApplication app) {
        return repository.save(app);
    }

    public List<StudentApplication> getAllApplications() {
        return repository.findAll();
    }

    public StudentApplication updateStatus(Long id, String status) {

        StudentApplication app = repository.findById(id).orElse(null);

        if (app != null) {
            app.setStatus(status);
            return repository.save(app);
        }

        return null;
    }
}