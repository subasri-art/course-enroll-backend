package com.example.college.service;

import com.example.college.model.Register;
import com.example.college.repository.RegisterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegisterService {

    @Autowired
    private RegisterRepository registerRepository;

    public Register saveApplication(Register register) {
        return registerRepository.save(register);
    }
}