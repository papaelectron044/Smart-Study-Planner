package com.vinit.smart_study_planner.controller;

import org.springframework.web.bind.annotation.*;
import com.vinit.smart_study_planner.entity.Student;
import com.vinit.smart_study_planner.service.StudentService;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/register")
    public Student register(@RequestBody Student student) {
        return studentService.registerStudent(student);
    }
    @PostMapping("/login")
public String login(
        @RequestBody Student student) {

    boolean success = studentService.loginStudent(
            student.getEmail(),
            student.getPasswordHash()
    );

    if (success) {
        return "Login successful!";
    }

    return "Invalid email or password!";
}
}