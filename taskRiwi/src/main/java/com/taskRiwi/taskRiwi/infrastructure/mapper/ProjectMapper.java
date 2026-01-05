package com.taskRiwi.taskRiwi.infrastructure.mapper;

import com.taskRiwi.taskRiwi.Domain.model.Project;
import com.taskRiwi.taskRiwi.infrastructure.persistence.entity.ProjectEntity;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {

    public ProjectEntity toEntity(Project project) {
        return new ProjectEntity(
                project.getId(),
                project.getOwnerId(),
                project.getName(),
                project.getStatus(),
                project.isDeleted()
        );
    }

    public Project toDomain(ProjectEntity entity) {
        return new Project(
                entity.getId(),
                entity.getOwnerId(),
                entity.getName(),
                entity.getStatus(),
                entity.isDeleted()
        );
    }
}
