package com.example.todoapp.repository;

import com.example.todoapp.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    long count();

    long countByCompleted(boolean completed);

    List<Task> findByDueDate(LocalDate dueDate);

    List<Task> findByCompleted(boolean completed);


    List<Task> findByDueDateAndCompleted(LocalDate dueDate, boolean completed);

}