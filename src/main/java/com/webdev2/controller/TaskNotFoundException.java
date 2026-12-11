package com.webdev2.controller;

/**
 * Task 5 — Custom exception thrown when a task ID is not found.
 */
public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(Long id) {
        super("Task not found with ID: " + id);
    }
}
