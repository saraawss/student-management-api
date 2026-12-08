package com.example.student.service;
import com.example.student.model.Student;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentService {
    public List<Student> getStudents() {
        return List.of(new Student(1, "Alex"), new Student(2, "Sam"));
    }
}
