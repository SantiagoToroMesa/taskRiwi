package com.taskRiwi.taskRiwi.Application.useCase.Project;

import com.taskRiwi.taskRiwi.Application.useCase.Command.CreateProjectCommand;
import com.taskRiwi.taskRiwi.Domain.model.Project;
import com.taskRiwi.taskRiwi.Domain.port.in.Project.CreateProjectUseCase;
import com.taskRiwi.taskRiwi.Domain.port.out.CurrentUserPort;
import com.taskRiwi.taskRiwi.Domain.port.out.ProjectRepositoryPort;
import com.taskRiwi.taskRiwi.Domain.valueObject.ProjectStatus;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateProjectService implements CreateProjectUseCase {

    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUserPort;

    public CreateProjectService(ProjectRepositoryPort projectRepository, CurrentUserPort currentUserPort) {
        this.projectRepository = projectRepository;
        this.currentUserPort = currentUserPort;
    }

    @Override
    public UUID create(CreateProjectCommand command) {

        UUID ownerId = currentUserPort.getCurrentUserId();

        Project project = new Project(
                UUID.randomUUID(),
        ownerId,
        command.name(),
        ProjectStatus.DRAFT,
        false
        );

        projectRepository.save(project);

        return project.getId();
    }
}