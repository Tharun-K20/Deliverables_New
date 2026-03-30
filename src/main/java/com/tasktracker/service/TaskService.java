package com.tasktracker.service;

import com.tasktracker.model.Task;
import com.tasktracker.model.TaskStatus;
import com.tasktracker.repository.TaskRepository;

import java.util.List;
import java.util.Optional;

public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task addTask(String title, String description) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty.");
        }
        return repository.save(title.trim(), description != null ? description.trim() : "");
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public void markTaskCompleted(int id) {
        Optional<Task> taskOpt = repository.findById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            if (task.getStatus() == TaskStatus.COMPLETED) {
                throw new IllegalStateException("Task is already completed.");
            }
            task.setStatus(TaskStatus.COMPLETED);
        } else {
            throw new IllegalArgumentException("Task ID " + id + " not found.");
        }
    }

    public void deleteTask(int id) {
        boolean deleted = repository.deleteById(id);
        if (!deleted) {
            throw new IllegalArgumentException("Task ID " + id + " not found.");
        }
    }
}