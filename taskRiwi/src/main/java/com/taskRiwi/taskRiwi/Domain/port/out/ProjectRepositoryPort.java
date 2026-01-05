package com.taskRiwi.taskRiwi.Domain.port.out;

import com.taskRiwi.taskRiwi.Domain.model.Project;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProjectRepositoryPort {

    Project save(Project project);

    Optional<Project> findById(UUID projectId);

    List<Project> findByOwnerId(UUID ownerId);

    boolean existsByIdAndOwnerId(UUID projectId, UUID ownerId);

}
