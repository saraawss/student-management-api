package com.example.student;
import com.example.student.service.StudentService;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
class StudentServiceTest {
    @Test void returnsStudents() {
        assertThat(new StudentService().getStudents()).hasSize(2);
    }
}
