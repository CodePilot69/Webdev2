package com.webdev2.controller;

import com.webdev2.model.Task;
import com.webdev2.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * Task 2, 4, 5 — Web controller for Task Tracker.
 *
 * GET  /tasks         → task-list view
 * GET  /tasks/{id}    → task-detail view (throws TaskNotFoundException if missing)
 * GET  /tasks/new     → task-form view (empty form)
 * POST /tasks         → save task + redirect (PRG), or redisplay form on errors
 */
@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Task 2 — GET /tasks
    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        return "task-list";
    }

    // Task 4 — GET /tasks/new (must come BEFORE /{id} to avoid conflict)
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("task", new Task());
        return "task-form";
    }

    // Task 2 — GET /tasks/{id}
    @GetMapping("/{id}")
    public String getTaskById(@PathVariable Long id, Model model) {
        Task task = taskService.getTaskById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        model.addAttribute("task", task);
        return "task-detail";
    }

    // Task 4 — POST /tasks
    @PostMapping
    public String createTask(@Valid @ModelAttribute Task task,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "task-form";
        }
        taskService.saveTask(task);
        return "redirect:/tasks";
    }

    // Delete
    @PostMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    // Toggle completed / pending
    @PostMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id) {
        taskService.toggleCompleted(id);
        return "redirect:/tasks";
    }

    // Task 5 — Exception handler for TaskNotFoundException
    @ExceptionHandler(TaskNotFoundException.class)
    public String handleNotFound(TaskNotFoundException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error/not-found";
    }
}
