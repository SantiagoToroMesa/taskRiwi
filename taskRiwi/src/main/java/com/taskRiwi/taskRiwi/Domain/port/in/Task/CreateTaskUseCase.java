package com.taskRiwi.taskRiwi.Domain.port.in.Task;

import com.taskRiwi.taskRiwi.Application.useCase.Command.CreateTaskCommand;

import java.util.UUID;

public interface CreateTaskUseCase {
    UUID execute(CreateTaskCommand command);
}
