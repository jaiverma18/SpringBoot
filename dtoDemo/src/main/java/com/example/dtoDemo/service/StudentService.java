package com.example.dtoDemo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.dtoDemo.DTO.StudentCreateRequestDTO;
import com.example.dtoDemo.DTO.StudentCreateResponseDTO;
import com.example.dtoDemo.DTO.StudentUpdateRequestDTO;
import com.example.dtoDemo.Exception.DuplicateResourceException;
import com.example.dtoDemo.Exception.ResourceNotFOundException;
import com.example.dtoDemo.entity.student;
import com.example.dtoDemo.repository.studentRepository;

@Service 
public class StudentService {
    //listen to an end point{/app/student Post}
    //Buissness logic
    //interact with DB
    //Response to client
    private studentRepository StudentRepository;
      
    public StudentService(studentRepository StudentRepository)
    {
        this.StudentRepository=StudentRepository;
    }
    public StudentCreateResponseDTO CreateStudent(StudentCreateRequestDTO studentRequestDTO)
    {
       student student=mapTOEntity(studentRequestDTO);
       if(emailExists(student))
        throw new DuplicateResourceException("Student with email "+student.getEmail()+" already exists");
       student studentresp= StudentRepository.save(student);
       return mapTODTO(studentresp);
    }
    public StudentCreateResponseDTO getStudentById(long id)
    {
       student studentResp=
       StudentRepository
       .findById(id)
       .orElseThrow(()-> new ResourceNotFOundException("Student with id "+id+" does not exist"));
      return mapTODTO(studentResp);
    }
        public List<StudentCreateResponseDTO> getAllStudents()
        {
            List<student> studentresp=StudentRepository.findByIsDeletedIsFalse();
            return studentresp.stream().map(this::mapTODTO).toList();
        }
        public StudentCreateResponseDTO updateStudent(Long id, StudentUpdateRequestDTO Student)
        {
            student student=mapUpdateToEntity(Student);
            student studentresp=StudentRepository.findByIdAndIsDeletedIsFalse(id).orElseThrow(()->new ResourceNotFOundException("Cant update student with id "+id+" as it does not exist"));
            studentresp.setUpdatedAt(LocalDateTime.now());
            studentresp.setName(Student.getName());
            studentresp.setAge(Student.getAge());
            studentresp.setRoom(Student.getRoom());
            studentresp.setSubject(Student.getSubject());
            studentresp.setIsDeleted(false);

            return mapTODTO(StudentRepository.save(studentresp));
       
        }
        public void deleteStudent(Long id)
        {
            student isPresent=
            StudentRepository
            .findById(id)
            .orElseThrow(()->new ResourceNotFOundException("Cant delete student with id "+id+" as it does not exist"));
            StudentRepository.delete(isPresent);
        }
        public void softDeleteStudent(Long id)
        {
           student existingStudent=StudentRepository
           .findByIdAndIsDeletedIsFalse(id)
           .orElseThrow(()->new ResourceNotFOundException("cant delete because it does not exist or is already soft deleted"));
           existingStudent.setIsDeleted(true);
           StudentRepository.save(existingStudent);
          
    }
    private student mapTOEntity(StudentCreateRequestDTO studentRequestDTO)
    {
        student student=new student();
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setName(studentRequestDTO.getName());
        student.setEmail(studentRequestDTO.getEmail());
        student.setAge(studentRequestDTO.getAge());
        student.setRoom(studentRequestDTO.getRoom());
        student.setSubject(studentRequestDTO.getSubject());
        student.setIsDeleted(false);
        return student;
    }
    private StudentCreateResponseDTO mapTODTO(student student)
    {
        StudentCreateResponseDTO studentResponseDTO=new StudentCreateResponseDTO();
        studentResponseDTO.setId(student.getId());
        studentResponseDTO.setName(student.getName());
        studentResponseDTO.setEmail(student.getEmail());
        studentResponseDTO.setAge(student.getAge());
        studentResponseDTO.setRoom(student.getRoom());
        studentResponseDTO.setSubject(student.getSubject());
        studentResponseDTO.setMessage("Student created successfully");
        studentResponseDTO.setCreatedAt(student.getCreatedAt());
        studentResponseDTO.setUpdatedAt(student.getUpdatedAt());
        return studentResponseDTO;
    }
    private student mapUpdateToEntity(StudentUpdateRequestDTO studentUpdateRequestDTO)
    {
        student student=new student();
        student.setName(studentUpdateRequestDTO.getName());
        student.setAge(studentUpdateRequestDTO.getAge());
        student.setRoom(studentUpdateRequestDTO.getRoom());
        student.setSubject(studentUpdateRequestDTO.getSubject());
        return student;
    }
    private boolean emailExists(student student)
    {
        return StudentRepository.existsByEmail(student.getEmail());
    }
}



