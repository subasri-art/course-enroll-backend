package com.example.college.repository;

import com.example.college.model.StudentApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentApplicationRepository extends JpaRepository<StudentApplication, Long> {
    // Provides save(), findAll(), findById()
}