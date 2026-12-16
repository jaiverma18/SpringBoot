package com.example.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

import org.springframework.http.ResponseEntity;
import com.example.Entity.Student;
import com.example.Service.studentService;

@RestController 
@RequestMapping ("/students")
public class StudentController {
    private studentService studentService;
    public StudentController(studentService studentService)
    {
        this.studentService=studentService;
    }

    @PostMapping 
    public ResponseEntity<Student> createStudent(@RequestBody Student student)
    {
        Student createdStudent=studentService.createStudent(student);
        return ResponseEntity.ok(createdStudent);
    }
    @GetMapping ("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable("id") Long id)
    {
        Student student=studentService.getStudentById(id);
        if(student==null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }
    @GetMapping 
    public ResponseEntity<List<Student>> getAllStudent()
    {
        List<Student> student=studentService.findAllStudents();
        return ResponseEntity.ok(student);
    }
}
