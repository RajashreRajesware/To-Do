package com.example.todoapp.service;


import com.example.todoapp.entity.Task;
import com.example.todoapp.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public  void saveTask(Task task){
        taskRepository.save(task);
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public void toggleTask(Long id) {

        Optional<Task> optionalTask = taskRepository.findById(id);

        if (optionalTask.isPresent()) {

            Task task = optionalTask.get();

            task.setCompleted(!task.isCompleted());

            taskRepository.save(task);
        }
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }


    public long getTotalTasks() {
        return taskRepository.count();
    }

    public long getCompletedTasks() {
        return taskRepository.countByCompleted(true);
    }

    public long getPendingTasks() {
        return taskRepository.countByCompleted(false);
    }


    public List<Task> searchTasks(LocalDate dueDate, String status) {

        if (dueDate == null) {

            if ("completed".equals(status)) {
                return taskRepository.findByCompleted(true);
            }

            if ("pending".equals(status)) {
                return taskRepository.findByCompleted(false);
            }

            return taskRepository.findAll();
        }


        if ("completed".equals(status)) {
            return taskRepository.findByDueDateAndCompleted(dueDate, true);
        }

        if ("pending".equals(status)) {
            return taskRepository.findByDueDateAndCompleted(dueDate, false);
        }

        return taskRepository.findByDueDate(dueDate);
    }
}

