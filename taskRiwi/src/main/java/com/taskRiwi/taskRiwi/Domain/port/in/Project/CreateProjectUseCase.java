package com.taskRiwi.taskRiwi.Domain.port.in.Project;

import com.taskRiwi.taskRiwi.Application.useCase.Command.CreateProjectCommand;

import java.util.UUID;

public interface CreateProjectUseCase {
    UUID create(CreateProjectCommand command);

}
