package com.taskRiwi.taskRiwi.Application.useCase.Task;

import com.taskRiwi.taskRiwi.Domain.model.Task;
import com.taskRiwi.taskRiwi.Domain.port.in.Task.UpdateTaskUseCase;
import com.taskRiwi.taskRiwi.Domain.port.out.CurrentUserPort;
import com.taskRiwi.taskRiwi.Domain.port.out.ProjectRepositoryPort;
import com.taskRiwi.taskRiwi.Domain.port.out.TaskRepositoryPort;
import com.taskRiwi.taskRiwi.infrastructure.exception.BadRequestException;
import com.taskRiwi.taskRiwi.infrastructure.exception.ForbiddenException;
import com.taskRiwi.taskRiwi.infrastructure.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class UpdateTaskService implements UpdateTaskUseCase {

    private final TaskRepositoryPort taskRepository;
    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUserPort;

    public UpdateTaskService(TaskRepositoryPort taskRepository,
                             ProjectRepositoryPort projectRepository,
                             CurrentUserPort currentUserPort) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.currentUserPort = currentUserPort;
    }

    @Override
    @Transactional
    public void execute(UUID taskId, String newTitle) {
        UUID currentUserId = currentUserPort.getCurrentUserId();

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        if (task.isCompleted()) {
            throw new BadRequestException("Cannot update a task that is already completed");
        }

        if (!projectRepository.existsByIdAndOwnerId(task.getProjectId(), currentUserId)) {
            throw new ForbiddenException("You don't have permission to edit this task");
        }

        Task updatedTask = new Task(
                task.getId(),
                task.getProjectId(),
                newTitle,
                task.isCompleted(),
                task.isDeleted()
        );

        taskRepository.save(updatedTask);
    }
}