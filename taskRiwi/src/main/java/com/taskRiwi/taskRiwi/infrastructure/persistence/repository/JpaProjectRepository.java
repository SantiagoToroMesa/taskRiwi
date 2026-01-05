package com.taskRiwi.taskRiwi.infrastructure.persistence.repository;

import com.taskRiwi.taskRiwi.infrastructure.persistence.entity.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JpaProjectRepository extends JpaRepository<ProjectEntity, UUID> {
    List<ProjectEntity> findByOwnerIdAndDeletedFalse(UUID ownerId);

    boolean existsByIdAndOwnerIdAndDeletedFalse(UUID id, UUID ownerId);
}
