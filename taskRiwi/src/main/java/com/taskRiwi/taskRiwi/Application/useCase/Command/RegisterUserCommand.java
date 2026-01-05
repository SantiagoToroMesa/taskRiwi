package com.taskRiwi.taskRiwi.Application.useCase.Command;

public record RegisterUserCommand(
    String username,
    String email,
    String password
) {
}
