package org.example.controller;

import org.example.model.TaskStatus;
import org.example.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public String tasksPage(Model model) {
        model.addAttribute("tasks", taskService.listAllTasks());
        return "tasks"; // будет найден templates/tasks.html
    }

    @PostMapping("/create")
    public String createTask(@RequestParam String title,
                             @RequestParam String description) {
        taskService.createTask(title, description, TaskStatus.TODO, null);
        return "redirect:/tasks";
    }
}
