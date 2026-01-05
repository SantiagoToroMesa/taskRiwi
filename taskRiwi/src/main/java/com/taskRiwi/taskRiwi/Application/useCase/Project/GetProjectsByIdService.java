package com.taskRiwi.taskRiwi.Application.useCase.Project;

import com.taskRiwi.taskRiwi.Domain.model.Project;
import com.taskRiwi.taskRiwi.Domain.port.in.Project.GetProjectsByIdUseCase;
import com.taskRiwi.taskRiwi.Domain.port.out.CurrentUserPort;
import com.taskRiwi.taskRiwi.Domain.port.out.ProjectRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class GetProjectsByIdService implements GetProjectsByIdUseCase {

    private final ProjectRepositoryPort projectRepository;
    private final CurrentUserPort currentUserPort;

    public GetProjectsByIdService(ProjectRepositoryPort projectRepository, CurrentUserPort currentUserPort) {
        this.projectRepository = projectRepository;
        this.currentUserPort = currentUserPort;
    }


    @Override
    public List<Project> findByOwnerId() {
        UUID ownerId = currentUserPort.getCurrentUserId();

        return projectRepository.findByOwnerId(ownerId);
    }
}