package com.taskRiwi.taskRiwi.Domain.port.in.User;

import com.taskRiwi.taskRiwi.Application.useCase.Command.RegisterUserCommand;

public interface RegisterUserUseCase {
    void register(RegisterUserCommand command);
}
