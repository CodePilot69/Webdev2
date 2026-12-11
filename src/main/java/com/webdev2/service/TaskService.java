package com.webdev2.service;

import com.webdev2.model.Task;
import com.webdev2.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Task 1 — Service layer.
 * Annotated @Service, depends on TaskRepository via constructor injection.
 */
@Service
public class TaskService {

    private final TaskRepository taskRepository;

    // Constructor injection — Spring provides TaskRepository
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public void toggleCompleted(Long id) {
        taskRepository.toggleCompleted(id);
    }
}
