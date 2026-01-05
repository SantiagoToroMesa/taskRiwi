package com.taskRiwi.taskRiwi.Application.useCase.Task;

import com.taskRiwi.taskRiwi.Domain.model.Task;
import com.taskRiwi.taskRiwi.Domain.port.in.Task.GetTasksByProjectUseCase;
import com.taskRiwi.taskRiwi.Domain.port.out.CurrentUserPort;
import com.taskRiwi.taskRiwi.Domain.port.out.ProjectRepositoryPort;
import com.taskRiwi.taskRiwi.Domain.port.out.TaskRepositoryPort;
import com.taskRiwi.taskRiwi.infrastructure.exception.ForbiddenException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class GetTasksByProjectService implements GetTasksByProjectUseCase {
    private final TaskRepositoryPort taskRepository;
    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUserPort;

    public GetTasksByProjectService(TaskRepositoryPort taskRepository, ProjectRepositoryPort projectRepository, CurrentUserPort currentUserPort) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.currentUserPort = currentUserPort;
    }


    @Override
    public List<Task> execute(UUID projectId) {
        UUID userId = currentUserPort.getCurrentUserId();

        // Seguridad: Validar que el proyecto es del usuario
        if (!projectRepository.existsByIdAndOwnerId(projectId, userId)) {
            throw new ForbiddenException("No tienes permiso para ver estas tareas");
        }

        return taskRepository.findByProjectIdAndDeletedFalse(projectId);
    }
}