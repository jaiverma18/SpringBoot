package com.example.Service;
import com.example.Entity.Student;
import com.example.Repository.studentRepository;
import java.util.List;

import org.springframework.stereotype.Service;

@Service 
public class studentService {
    studentRepository studentRepository;

    public studentService(studentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student)
    {
        return studentRepository.addStudent(student);
    }
    public Student getStudentById(Long id)
    {
        return studentRepository.getStudentById(id);
    }
    public List<Student> findAllStudents()
    {
        return studentRepository.findAll();
    }
}
