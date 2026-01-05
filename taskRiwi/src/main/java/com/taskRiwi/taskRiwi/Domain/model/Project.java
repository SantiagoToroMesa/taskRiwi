package com.taskRiwi.taskRiwi.Domain.model;
import com.taskRiwi.taskRiwi.Domain.valueObject.ProjectStatus;

import java.util.UUID;

public class Project {

    private final UUID id;
    private final UUID ownerId;
    private final String name;
    private ProjectStatus status;
    private boolean deleted;

    public Project(UUID id, UUID ownerId, String name, ProjectStatus status, boolean deleted) {
        this.id = id;
        this.ownerId = ownerId;
        this.name = name;
        this.status = status;
        this.deleted = deleted;
    }

    public void activate(boolean hasAtLeastOneTask) {
        if (this.deleted) {
            throw new IllegalStateException("Project is deleted");
        }
        if (this.status == ProjectStatus.ACTIVE) {
            throw new IllegalStateException("Project already active");
        }
        if (!hasAtLeastOneTask) {
            throw new IllegalStateException("Project must have at least one task to be activated");
        }
        this.status = ProjectStatus.ACTIVE;
    }

    public UUID getId() { return id; }
    public UUID getOwnerId() { return ownerId; }
    public String getName() { return name; }
    public ProjectStatus getStatus() { return status; }
    public boolean isDeleted() { return deleted; }

    public void delete() {
        if (this.deleted) {
            throw new IllegalStateException("Project is already deleted");
        }
        this.deleted = true;
    }
}
