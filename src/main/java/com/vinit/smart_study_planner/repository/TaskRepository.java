package com.vinit.smart_study_planner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vinit.smart_study_planner.entity.Task;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStudentId(Long studentId);

}