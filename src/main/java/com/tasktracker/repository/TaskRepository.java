package com.tasktracker.repository;

import com.tasktracker.model.Task;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    // Create
    public Task save(String title, String description) {
        Task newTask = new Task(nextId++, title, description);
        tasks.add(newTask);

        return newTask;
    }

    // Read All
    public List<Task> findAll() {
        return new ArrayList<>(tasks); // Return a copy to protect internal list
    }

    // Read One
    public Optional<Task> findById(int id) {
        return tasks.stream()
                .filter(task -> task.getTaskId() == id)
                .findFirst();
    }

    // Delete
    public boolean deleteById(int id) {
        return tasks.removeIf(task -> task.getTaskId() == id);
    }
}