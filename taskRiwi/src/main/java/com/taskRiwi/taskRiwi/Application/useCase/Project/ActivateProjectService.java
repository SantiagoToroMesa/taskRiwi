package com.taskRiwi.taskRiwi.Application.useCase.Project;

import com.taskRiwi.taskRiwi.Domain.model.Project;
import com.taskRiwi.taskRiwi.Domain.port.in.Project.ActivateProjectUseCase;
import com.taskRiwi.taskRiwi.Domain.port.out.*;
import com.taskRiwi.taskRiwi.Domain.valueObject.ProjectStatus;
import com.taskRiwi.taskRiwi.infrastructure.exception.BadRequestException;
import com.taskRiwi.taskRiwi.infrastructure.exception.ForbiddenException;
import com.taskRiwi.taskRiwi.infrastructure.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class ActivateProjectService implements ActivateProjectUseCase {

    private final ProjectRepositoryPort projectRepository;
    private final TaskRepositoryPort taskRepository;
    private final CurrentUserPort currentUserPort;
    private final AuditLogPort auditLogPort;
    private final NotificationPort notificationPort;

    public ActivateProjectService(
            ProjectRepositoryPort projectRepository,
            TaskRepositoryPort taskRepository,
            CurrentUserPort currentUserPort,
            AuditLogPort auditLogPort,
            NotificationPort notificationPort) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.currentUserPort = currentUserPort;
        this.auditLogPort = auditLogPort;
        this.notificationPort = notificationPort;
    }

    @Override
    @Transactional
    public void execute(UUID projectId) {
        UUID currentUserId = currentUserPort.getCurrentUserId();

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (!project.getOwnerId().equals(currentUserId)) {
            throw new ForbiddenException("You are not authorized to activate this project");
        }

        boolean hasTasks = taskRepository.countByProjectIdAndDeletedFalse(projectId) > 0;

        try {
            project.activate(hasTasks);
        } catch (IllegalStateException e) {
            throw new BadRequestException(e.getMessage());
        }

        projectRepository.save(project);

        auditLogPort.register("PROJECT_ACTIVATED", project.getId());
        notificationPort.send("Project '" + project.getName() + "' is now active.");
    }
}