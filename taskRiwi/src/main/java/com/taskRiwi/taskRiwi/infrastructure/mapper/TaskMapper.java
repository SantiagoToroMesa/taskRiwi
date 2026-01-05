package com.taskRiwi.taskRiwi.infrastructure.mapper;

import com.taskRiwi.taskRiwi.Domain.model.Task;
import com.taskRiwi.taskRiwi.infrastructure.persistence.entity.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {


    public Task toDomain(TaskEntity entity) {
        if (entity == null) return null;

        return new Task(
                entity.getId(),
                entity.getProjectId(),
                entity.getTitle(),
                entity.isCompleted(),
                entity.isDeleted()
        );
    }

    public TaskEntity toEntity(Task domain) {
        if (domain == null) return null;

        TaskEntity entity = new TaskEntity();
        entity.setId(domain.getId());
        entity.setProjectId(domain.getProjectId());
        entity.setTitle(domain.getTitle());
        entity.setCompleted(domain.isCompleted());
        entity.setDeleted(domain.isDeleted());

        return entity;
    }
}