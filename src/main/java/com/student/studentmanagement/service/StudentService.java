package com.student.studentmanagement.service;

import com.student.studentmanagement.entity.Student;

import java.util.List;
import org.springframework.data.domain.Page;

public interface StudentService {

    Student saveStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student updateStudent(Student student, Long id);

    void deleteStudent(Long id);

    Student getStudentByEmail(String email);

    Page<Student> getAllStudentsWithPagination(
            int page,
            int size,
            String sortBy
    );
}