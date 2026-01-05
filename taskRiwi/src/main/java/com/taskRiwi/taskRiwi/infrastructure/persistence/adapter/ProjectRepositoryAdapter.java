package com.taskRiwi.taskRiwi.infrastructure.persistence.adapter;

import com.taskRiwi.taskRiwi.Domain.model.Project;
import com.taskRiwi.taskRiwi.Domain.port.out.ProjectRepositoryPort;
import com.taskRiwi.taskRiwi.infrastructure.mapper.ProjectMapper;
import com.taskRiwi.taskRiwi.infrastructure.persistence.entity.ProjectEntity;
import com.taskRiwi.taskRiwi.infrastructure.persistence.repository.JpaProjectRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ProjectRepositoryAdapter implements ProjectRepositoryPort {

    private final JpaProjectRepository repository;
    private final ProjectMapper mapper;

    public ProjectRepositoryAdapter(JpaProjectRepository repository, ProjectMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Project save(Project project) {
        ProjectEntity entity = mapper.toEntity(project);
        return mapper.toDomain(repository.save(entity));
    }

    @Override
    public Optional<Project> findById(UUID projectId) {
        return repository.findById(projectId)
                .filter(entity -> !entity.isDeleted())
                .map(mapper::toDomain);
    }

    @Override
    public List<Project> findByOwnerId(UUID ownerId) {
        return repository.findByOwnerIdAndDeletedFalse(ownerId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsByIdAndOwnerId(UUID projectId, UUID ownerId) {
        return repository.existsByIdAndOwnerIdAndDeletedFalse(projectId, ownerId);
    }
}
