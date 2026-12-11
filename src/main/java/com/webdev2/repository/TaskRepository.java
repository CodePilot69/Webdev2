package com.webdev2.repository;

import com.webdev2.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Task 1 — Repository layer.
 * In-memory List<Task> storage, no database needed.
 */
@Repository
public class TaskRepository {

    private final List<Task>   tasks   = new ArrayList<>();
    private final AtomicLong   counter = new AtomicLong(1);

    // Pre-load sample tasks
    public TaskRepository() {
        save(new Task(null, "Buy groceries",    "Milk, eggs, bread",          false));
        save(new Task(null, "Read a book",      "Finish Clean Code chapter 3", true));
        save(new Task(null, "Exercise",         "30 minutes jogging",          false));
    }

    public List<Task> findAll() {
        return List.copyOf(tasks);
    }

    public Optional<Task> findById(Long id) {
        return tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    public Task save(Task task) {
        task.setId(counter.getAndIncrement());
        tasks.add(task);
        return task;
    }

    public void deleteById(Long id) {
        tasks.removeIf(t -> t.getId().equals(id));
    }

    public void toggleCompleted(Long id) {
        tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .ifPresent(t -> t.setCompleted(!t.isCompleted()));
    }
}
