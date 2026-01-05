package com.taskRiwi.taskRiwi.Application.useCase.Task;

import com.taskRiwi.taskRiwi.Domain.model.Task;
import com.taskRiwi.taskRiwi.Domain.port.in.Task.CompleteTaskUseCase;
import com.taskRiwi.taskRiwi.Domain.port.out.CurrentUserPort;
import com.taskRiwi.taskRiwi.Domain.port.out.ProjectRepositoryPort;
import com.taskRiwi.taskRiwi.Domain.port.out.TaskRepositoryPort;
import com.taskRiwi.taskRiwi.infrastructure.exception.ForbiddenException;
import com.taskRiwi.taskRiwi.infrastructure.exception.ResourceNotFoundException;
import com.taskRiwi.taskRiwi.infrastructure.exception.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CompleteTaskService implements CompleteTaskUseCase {

    private final TaskRepositoryPort taskRepository;
    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUserPort;

    public CompleteTaskService(TaskRepositoryPort taskRepository,
                               ProjectRepositoryPort projectRepository,
                               CurrentUserPort currentUserPort) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.currentUserPort = currentUserPort;
    }

    @Override
    @Transactional
    public void execute(UUID taskId) {
        UUID currentUserId = currentUserPort.getCurrentUserId();

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with ID: " + taskId));

        if (!projectRepository.existsByIdAndOwnerId(task.getProjectId(), currentUserId)) {
            throw new ForbiddenException("You don't have permission to complete tasks in this project");
        }

        try {
            task.complete();
        } catch (IllegalStateException e) {
            throw new BadRequestException(e.getMessage());
        }

        taskRepository.save(task);
    }
}