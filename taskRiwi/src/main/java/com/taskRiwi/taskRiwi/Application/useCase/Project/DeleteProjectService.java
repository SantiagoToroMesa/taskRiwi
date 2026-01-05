package com.taskRiwi.taskRiwi.Application.useCase.Project;

import com.taskRiwi.taskRiwi.Domain.model.Project;
import com.taskRiwi.taskRiwi.Domain.port.in.Project.DeleteProjectUseCase;
import com.taskRiwi.taskRiwi.Domain.port.out.CurrentUserPort;
import com.taskRiwi.taskRiwi.Domain.port.out.ProjectRepositoryPort;
import com.taskRiwi.taskRiwi.infrastructure.exception.ForbiddenException;
import com.taskRiwi.taskRiwi.infrastructure.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeleteProjectService implements DeleteProjectUseCase {
    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUserPort;

    public DeleteProjectService(ProjectRepositoryPort projectRepository, CurrentUserPort currentUserPort) {
        this.projectRepository = projectRepository;
        this.currentUserPort = currentUserPort;
    }

    @Override
    @Transactional
    public void execute(UUID projectId) {
        UUID userId = currentUserPort.getCurrentUserId();

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (!project.getOwnerId().equals(userId)) {
            throw new ForbiddenException("No eres el dueño de este proyecto");
        }

        project.delete();
        projectRepository.save(project);
    }
}