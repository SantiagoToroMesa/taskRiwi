package com.taskRiwi.taskRiwi.infrastructure.persistence.adapter;

import com.taskRiwi.taskRiwi.Domain.model.Task;
import com.taskRiwi.taskRiwi.Domain.port.out.TaskRepositoryPort;
import com.taskRiwi.taskRiwi.infrastructure.mapper.TaskMapper;
import com.taskRiwi.taskRiwi.infrastructure.persistence.entity.TaskEntity;
import com.taskRiwi.taskRiwi.infrastructure.persistence.repository.JpaTaskRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository // 👈 Esto soluciona el error UnsatisfiedDependencyException
public class TaskRepositoryAdapter implements TaskRepositoryPort {

    private final JpaTaskRepository repository;
    private final TaskMapper mapper;

    public TaskRepositoryAdapter(JpaTaskRepository repository, TaskMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Task save(Task task) {
        TaskEntity entity = mapper.toEntity(task);
        TaskEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Task> findById(UUID id) {
        return repository.findById(id)
                .filter(entity -> !entity.isDeleted()) // Soft delete filter
                .map(mapper::toDomain);
    }

    @Override
    public List<Task> findByProjectIdAndDeletedFalse(UUID projectId) {
        return repository.findByProjectIdAndDeletedFalse(projectId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public long countByProjectIdAndDeletedFalse(UUID projectId) {
        return repository.countByProjectIdAndDeletedFalse(projectId);
    }
}