package com.example.todoapp.controller;


import com.example.todoapp.entity.Task;
import com.example.todoapp.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TaskController {

    private final TaskService taskService ;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("tasks", taskService.getAllTasks());
        model.addAttribute("task", new Task());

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
