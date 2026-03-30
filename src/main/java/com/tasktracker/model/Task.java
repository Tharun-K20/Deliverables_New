package com.tasktracker.model;

public class Task {
    private int taskId;
    private String title;
    private String description;
    private TaskStatus status;

    public Task(int taskId, String title, String description) {
        this.taskId = taskId;
        this.title = title;
        this.description = description != null ? description : "";
        this.status = TaskStatus.PENDING;
    }

    public int getTaskId() { return taskId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TaskStatus getStatus() { return status; }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s - %s | Status: %s",
                taskId, title, (description.isEmpty() ? "No Description" : description), status);
    }
}