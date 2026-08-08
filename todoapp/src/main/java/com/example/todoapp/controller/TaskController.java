package com.example.todoapp.controller;


import com.example.todoapp.entity.Task;
import com.example.todoapp.service.TaskService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class TaskController {

    private final TaskService taskService ;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String home(Model model) {

        LocalDate today = LocalDate.now();

        List<Task> tasks = taskService.searchTasks(today, "all");

        model.addAttribute("tasks", tasks);
        model.addAttribute("task", new Task());

        long completed = tasks.stream()
                .filter(Task::isCompleted)
                .count();

        long pending = tasks.stream()
                .filter(task -> !task.isCompleted())
                .count();

        model.addAttribute("totalTasks", tasks.size());
        model.addAttribute("completedTasks", completed);
        model.addAttribute("pendingTasks", pending);

        model.addAttribute("selectedDate", today);
        model.addAttribute("selectedStatus", "all");

        return "index";
    }

    @GetMapping("/search")
    public String searchTasks(

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate dueDate,

            @RequestParam(defaultValue = "all")
            String status,

            Model model) {

        List<Task> tasks = taskService.searchTasks(dueDate, status);

        List<Task> allTasks;

        if (dueDate == null) {
            allTasks = taskService.getAllTasks();
        } else {
            allTasks = taskService.searchTasks(dueDate, "all");
        }

        long completed = allTasks.stream()
                .filter(Task::isCompleted)
                .count();

        long pending = allTasks.stream()
                .filter(task -> !task.isCompleted())
                .count();

        model.addAttribute("tasks", tasks);
        model.addAttribute("task", new Task());

        model.addAttribute("totalTasks", allTasks.size());
        model.addAttribute("completedTasks", completed);
        model.addAttribute("pendingTasks", pending);

        model.addAttribute("selectedDate", dueDate);
        model.addAttribute("selectedStatus", status);

        return "index";
    }

    @PostMapping("/add")
    public String addTask(@ModelAttribute Task task) {

        taskService.saveTask(task);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);

        return "redirect:/";
    }

    @GetMapping("/toggle/{id}")
    public String toggleTask(@PathVariable Long id) {

        taskService.toggleTask(id);

        return "redirect:/";
    }


    @GetMapping("/edit/{id}")
    public String editTask(@PathVariable Long id, Model model) {

        Task task = taskService.getTaskById(id);

        model.addAttribute("task", task);

        return "edit-task";
    }

    @PostMapping("/update")
    public String updateTask(@ModelAttribute Task task) {

        taskService.saveTask(task);

        return "redirect:/";
    }
}
