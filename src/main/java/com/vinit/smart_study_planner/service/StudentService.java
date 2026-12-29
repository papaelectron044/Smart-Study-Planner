package com.vinit.smart_study_planner.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.vinit.smart_study_planner.entity.Student;
import com.vinit.smart_study_planner.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(
            StudentRepository studentRepository,
            PasswordEncoder passwordEncoder) {

        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public boolean loginStudent(String email, String password) {
    Student student = studentRepository.findByEmail(email)
            .orElse(null);

    if (student == null) {
        return false;
    }

    return passwordEncoder.matches(
            password,
            student.getPasswordHash()
    );
}

    public Student registerStudent(Student student) {
        

        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }

        student.setPasswordHash(
            passwordEncoder.encode(student.getPasswordHash())
        );

        return studentRepository.save(student);
    }
}