package com.taskRiwi.taskRiwi.Application.useCase.Command;

import java.util.UUID;


public record CreateTaskCommand(
        @io.swagger.v3.oas.annotations.media.Schema(hidden = true)
        UUID projectId,
        String title
) {}