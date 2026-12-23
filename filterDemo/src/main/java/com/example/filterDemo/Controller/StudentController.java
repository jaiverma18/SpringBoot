package com.example.filterDemo.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.filterDemo.DTO.Student;
import com.example.filterDemo.DTO.studentResponseDto;
import com.example.filterDemo.Service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    StudentService studentService;
    
    public StudentController(StudentService studentService)
    {
        this.studentService=studentService;
    }

    @PostMapping
    public ResponseEntity<studentResponseDto> createStudent(@RequestBody Student student) 
    {
      studentResponseDto response=studentService.create(student);
      return ResponseEntity.ok(response);
    }
    
}
