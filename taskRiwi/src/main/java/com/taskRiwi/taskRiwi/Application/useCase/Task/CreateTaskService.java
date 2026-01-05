package com.taskRiwi.taskRiwi.Application.useCase.Task;

import com.taskRiwi.taskRiwi.Application.useCase.Command.CreateTaskCommand;
import com.taskRiwi.taskRiwi.Domain.model.Task;
import com.taskRiwi.taskRiwi.Domain.port.in.Task.CreateTaskUseCase;
import com.taskRiwi.taskRiwi.Domain.port.out.CurrentUserPort;
import com.taskRiwi.taskRiwi.Domain.port.out.ProjectRepositoryPort;
import com.taskRiwi.taskRiwi.Domain.port.out.TaskRepositoryPort;
import com.taskRiwi.taskRiwi.infrastructure.exception.ForbiddenException;
import com.taskRiwi.taskRiwi.infrastructure.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateTaskService implements CreateTaskUseCase {

    private final TaskRepositoryPort taskRepository;
    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUserPort;

    public CreateTaskService(TaskRepositoryPort taskRepository,
                             ProjectRepositoryPort projectRepository,
                             CurrentUserPort currentUserPort) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.currentUserPort = currentUserPort;
    }

    @Override
    public UUID execute(CreateTaskCommand command) {
        UUID currentUserId = currentUserPort.getCurrentUserId();

        var project = projectRepository.findById(command.projectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with ID: " + command.projectId()));

        if (!project.getOwnerId().equals(currentUserId)) {
            throw new ForbiddenException("You don't have permission to add tasks to this project");
        }

        Task task = new Task(
                UUID.randomUUID(),
                command.projectId(),
                command.title(),
                false,
                false
        );

        return taskRepository.save(task).getId();
    }
}