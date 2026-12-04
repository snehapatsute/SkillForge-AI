package com.skillforge.skillforge_backend.service;

import org.springframework.stereotype.Service;

@Service
public class StudentService{
    public String getStudentMessage(String name){
        return "Welcome to skillforge AI, "+name;
    }
}