package com.taskRiwi.taskRiwi.Application.useCase.Command;

import jakarta.validation.constraints.NotBlank;

public record CreateProjectCommand(
        @NotBlank
        String name
) {
}
