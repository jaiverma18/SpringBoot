package com.example.dtoDemo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.dtoDemo.DTO.StudentCreateRequestDTO;
import com.example.dtoDemo.DTO.StudentCreateResponseDTO;
import com.example.dtoDemo.DTO.StudentUpdateRequestDTO;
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
       student.setCreatedAt(LocalDateTime.now());
       student.setUpdatedAt(LocalDateTime.now());
       student studentresp= StudentRepository.save(student);
       return mapTODTO(studentresp);
    }
    public StudentCreateResponseDTO getStudentById(long id)
    {
        Optional<student> studentresp= StudentRepository.findByIdAndIsDeletedIsFalse(id);

        if(studentresp.isPresent())
        {
            return mapTODTO(studentresp.get());
        }
        return null;
        }
        public List<StudentCreateResponseDTO> getAllStudents()
        {
            List<student> studentresp=StudentRepository.findByIsDeletedIsFalse();
            if(studentresp.isEmpty())
            {
                return null;
            }
            return studentresp.stream().map(this::mapTODTO).toList();
        }
        public StudentCreateResponseDTO updateStudent(Long id, StudentUpdateRequestDTO Student)
        {
            student student=mapUpdateToEntity(Student);
            Optional<student> existingStudent=StudentRepository.findByIdAndIsDeletedIsFalse(id);
            if(!existingStudent.isPresent())
            {
                return null;
            }
            student studentresp=existingStudent.get();
            studentresp.setUpdatedAt(LocalDateTime.now());
            studentresp.setName(Student.getName());
            studentresp.setAge(Student.getAge());
            studentresp.setRoom(Student.getRoom());
            studentresp.setSubject(Student.getSubject());
            studentresp.setIsDeleted(false);

            return mapTODTO(StudentRepository.save(studentresp));
       
        }
        public boolean deleteStudent(Long id)
        {
            boolean isPresent=StudentRepository.existsById(id);
            if(!isPresent)
                return false;
            StudentRepository.deleteById(id);
            return true;
        }
        public Boolean softDeleteStudent(Long id)
        {
           Optional<student> existingStudent=StudentRepository.findByIdAndIsDeletedIsFalse(id);
           if(existingStudent.isPresent())
           {
           student studentresp=existingStudent.get();
           studentresp.setIsDeleted(true);
           StudentRepository.save(studentresp);
           return true;
           }
           return false;
    }
    private student mapTOEntity(StudentCreateRequestDTO studentRequestDTO)
    {
        student student=new student();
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
}



