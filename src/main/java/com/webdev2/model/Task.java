package com.webdev2.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Task 1 — Domain model (encapsulated).
 * Fields: id, title, description, completed
 */
public class Task {

    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 2, max = 100, message = "Title must be between 2 and 100 characters")
    private String title;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    private boolean completed = false;

    // No-arg constructor required for Thymeleaf form binding
    public Task() {}

    public Task(Long id, String title, String description, boolean completed) {
        this.id          = id;
        this.title       = title;
        this.description = description;
        this.completed   = completed;
    }

    public Long    getId()                      { return id; }
    public void    setId(Long id)               { this.id = id; }

    public String  getTitle()                   { return title; }
    public void    setTitle(String title)       { this.title = title; }

    public String  getDescription()             { return description; }
    public void    setDescription(String d)     { this.description = d; }

    public boolean isCompleted()                { return completed; }
    public void    setCompleted(boolean c)      { this.completed = c; }
}
