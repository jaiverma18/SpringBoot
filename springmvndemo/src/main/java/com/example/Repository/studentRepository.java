 package com.example.Repository;
 import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;
import com.example.Entity.Student;
@Repository 
public class studentRepository {
    private Map<Long ,Student> studentMap;
    public studentRepository(){
        studentMap=new HashMap<>();
    }

    public Student addStudent(Student student){
        studentMap.put(student.getId(),student);
        return student;
    }
    public Student getStudentById(Long id){
        return studentMap.get(id);
    }
    public List<Student> findAll(){
        return new ArrayList<>(studentMap.values());
    }
}
