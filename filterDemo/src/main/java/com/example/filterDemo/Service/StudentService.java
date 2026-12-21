package com.example.filterDemo.Service;

import org.springframework.stereotype.Service;

import com.example.filterDemo.DTO.Student;

@Service
public class StudentService {

    public void create(Student student)
    {
        System.out.println("Student is created");
        System.out.println(student.getEmail());
        System.out.println(student.getName());
    }
    
}
