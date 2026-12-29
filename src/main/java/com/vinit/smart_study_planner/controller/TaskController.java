package com.vinit.smart_study_planner.controller;

import org.springframework.web.bind.annotation.*;
import com.vinit.smart_study_planner.entity.Task;
import com.vinit.smart_study_planner.entity.Student;
import com.vinit.smart_study_planner.repository.TaskRepository;
import com.vinit.smart_study_planner.repository.StudentRepository;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskRepository taskRepository;
    private final StudentRepository studentRepository;

    public TaskController(
            TaskRepository taskRepository,
            StudentRepository studentRepository) {
        this.taskRepository = taskRepository;
        this.studentRepository = studentRepository;
    }

    @PostMapping
    public Task addTask(
            @RequestParam String email,
            @RequestBody Task task) {

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("Student not found"));

        task.setStudent(student);
        return taskRepository.save(task);
    }

    @GetMapping
    public List<Task> getTasks(@RequestParam String email) {

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("Student not found"));

        return taskRepository.findByStudentId(student.getId());
    }

    @PutMapping("/{id}")
    public Task updateTask(
            @PathVariable Long id,
            @RequestParam String email,
            @RequestBody Task updatedTask) {

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("Student not found"));

        Task task = taskRepository.findById(id)
                .filter(t -> t.getStudent().getId()
                        .equals(student.getId()))
                .orElseThrow(() ->
                    new RuntimeException("Task not found"));

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setSubject(updatedTask.getSubject());
        task.setDueDate(updatedTask.getDueDate());
        task.setPriority(updatedTask.getPriority());
        task.setStatus(updatedTask.getStatus());

        return taskRepository.save(task);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(
            @PathVariable Long id,
            @RequestParam String email) {

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("Student not found"));

        Task task = taskRepository.findById(id)
                .filter(t -> t.getStudent().getId()
                        .equals(student.getId()))
                .orElseThrow(() ->
                    new RuntimeException("Task not found"));

        taskRepository.delete(task);
        return "Task deleted successfully!";
    }
}