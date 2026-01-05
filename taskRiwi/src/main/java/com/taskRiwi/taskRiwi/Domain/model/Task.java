package com.taskRiwi.taskRiwi.Domain.model;

import java.util.UUID;

public class Task {

    private final UUID id;
    private final UUID projectId;
    private final String title;
    private boolean completed;
    private boolean deleted;

    public Task(UUID id, UUID projectId, String title, boolean completed, boolean deleted) {
        this.id = id;
        this.projectId = projectId;
        this.title = title;
        this.completed = completed;
        this.deleted = deleted;
    }

    public void complete() {
        if (this.deleted) {
            throw new IllegalStateException("Task is deleted");
        }
        if (this.completed) {
            throw new IllegalStateException("Task already completed");
        }
        this.completed = true;
    }

    // Getters
    public UUID getId() { return id; }
    public UUID getProjectId() { return projectId; }
    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }
    public boolean isDeleted() { return deleted; }
}
