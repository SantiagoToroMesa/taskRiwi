package com.taskRiwi.taskRiwi.Application.useCase.Command;

public record LoginUserCommand(
    String email,
    String password
) {
}
