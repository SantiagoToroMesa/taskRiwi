package com.taskRiwi.taskRiwi.Domain.port.out;

import com.taskRiwi.taskRiwi.Domain.model.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepositoryPort {
    Task save(Task task);
    Optional<Task> findById(UUID id);
    List<Task> findByProjectIdAndDeletedFalse(UUID projectId);
    long countByProjectIdAndDeletedFalse(UUID projectId);
}