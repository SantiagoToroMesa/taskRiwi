package com.taskRiwi.taskRiwi.Application.useCase.Task;

import com.taskRiwi.taskRiwi.Domain.model.Task;
import com.taskRiwi.taskRiwi.Domain.port.in.Task.DeleteTaskUseCase;
import com.taskRiwi.taskRiwi.Domain.port.out.CurrentUserPort;
import com.taskRiwi.taskRiwi.Domain.port.out.ProjectRepositoryPort;
import com.taskRiwi.taskRiwi.Domain.port.out.TaskRepositoryPort;
import com.taskRiwi.taskRiwi.infrastructure.exception.ForbiddenException;
import com.taskRiwi.taskRiwi.infrastructure.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeleteTaskService implements DeleteTaskUseCase {
    private final TaskRepositoryPort taskRepository;
    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUserPort;

    public DeleteTaskService(TaskRepositoryPort taskRepository, ProjectRepositoryPort projectRepository, CurrentUserPort currentUserPort) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.currentUserPort = currentUserPort;
    }

    @Override
    @Transactional
    public void execute(UUID taskId) {
        UUID userId = currentUserPort.getCurrentUserId();

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        if (!projectRepository.existsByIdAndOwnerId(task.getProjectId(), userId)) {
            throw new ForbiddenException("No tienes permiso para eliminar esta tarea");
        }

        Task deletedTask = new Task(
                task.getId(),
                task.getProjectId(),
                task.getTitle(),
                task.isCompleted(),
                true
        );

        taskRepository.save(deletedTask);
    }
}
