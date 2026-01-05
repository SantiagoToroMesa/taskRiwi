package com.taskRiwi.taskRiwi.Domain.port.in.User;

import com.taskRiwi.taskRiwi.Application.useCase.Command.LoginUserCommand;

public interface LoginUserUseCase {
    String login(LoginUserCommand command);
}
