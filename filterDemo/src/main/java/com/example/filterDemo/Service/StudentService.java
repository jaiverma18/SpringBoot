package com.example.filterDemo.Service;

import org.springframework.stereotype.Service;

import com.example.filterDemo.DTO.Student;
import com.example.filterDemo.DTO.studentResponseDto;

@Service
public class StudentService {

    public studentResponseDto create(Student student)
    {
        studentResponseDto response=new studentResponseDto();
        response.setName(student.getName());
        response.setEmail(student.getEmail());
        return response;
    }
    
}
