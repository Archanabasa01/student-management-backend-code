package com.student.studentmanagement.service.impl;
import com.student.studentmanagement.exception.StudentNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Sort;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.student.studentmanagement.entity.Student;
import com.student.studentmanagement.repository.StudentRepository;
import com.student.studentmanagement.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentServiceImpl.class);

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student saveStudent(Student student) {

        logger.info("Saving student with email: {}", student.getEmail());

        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {

        logger.info("GET ALL STUDENTS METHOD CALLED");

        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: " + id
                        )
                );
    }

    @Override
    public Student updateStudent(Student student, Long id) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: " + id
                        )
                );

        existingStudent.setFirstName(student.getFirstName());
        existingStudent.setLastName(student.getLastName());
        existingStudent.setEmail(student.getEmail());

        return studentRepository.save(existingStudent);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
    @Override
    public Student getStudentByEmail(String email) {

        logger.info("Searching student with email: {}", email);

        Student student = studentRepository.findByEmail(email);

        if (student == null) {
            throw new StudentNotFoundException(
                    "Student not found with email: " + email
            );
        }

        return student;
    }

    @Override
    public Page<Student> getAllStudentsWithPagination(
            int page,
            int size,
            String sortBy) {

        return studentRepository.findAll(
                PageRequest.of(
                        page,
                        size,
                        Sort.by(sortBy)
                )
        );
    }
}