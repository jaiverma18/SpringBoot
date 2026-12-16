package com.example.dtoDemo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.dtoDemo.DTO.StudentCreateRequestDTO;
import com.example.dtoDemo.DTO.StudentCreateResponseDTO;
import com.example.dtoDemo.DTO.StudentUpdateRequestDTO;
import com.example.dtoDemo.entity.student;
import com.example.dtoDemo.service.StudentService;

import jakarta.validation.Valid;
@RestController //bean created and managed by spring stored is Ioc
@RequestMapping ("/api/students" )
public class studentContoller {
     StudentService studentService;

      studentContoller(StudentService studentService)
     {
        this.studentService=studentService;
     }

    @PostMapping
    public ResponseEntity<StudentCreateResponseDTO> createStudent(@Valid @RequestBody StudentCreateRequestDTO studentRequestDTO)
    {
       StudentCreateResponseDTO createdStudent= studentService.CreateStudent(studentRequestDTO);

       return ResponseEntity.status(201).body(createdStudent);
    }
    @GetMapping ("/{id}")
    public ResponseEntity<StudentCreateResponseDTO> getStudentById(@PathVariable Long id)
    {
      StudentCreateResponseDTO studentresp=studentService.getStudentById(id);
    
      return ResponseEntity.status(200).body(studentresp);
    }
    @GetMapping 
    public ResponseEntity<List<StudentCreateResponseDTO>>getAllStudents()
    {
      List<StudentCreateResponseDTO> studentresp=studentService.getAllStudents();   
      return ResponseEntity.ok(studentresp);
    }
    @PutMapping
    public ResponseEntity<StudentCreateResponseDTO> updateSudent(@RequestParam  Long id,@RequestBody StudentUpdateRequestDTO Student)
    {
      StudentCreateResponseDTO updatedStudent=studentService.updateStudent(id,Student);
      return ResponseEntity.status(200).body(updatedStudent);
    }
    @DeleteMapping 
    public ResponseEntity<String> deleteStudent(@RequestParam Long id)
    {
      studentService.deleteStudent(id);
      return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @PatchMapping("/delete-soft")
    public ResponseEntity<String> softDeleteStudent(@RequestParam Long id){
     studentService.softDeleteStudent(id);
      return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    
    
}
