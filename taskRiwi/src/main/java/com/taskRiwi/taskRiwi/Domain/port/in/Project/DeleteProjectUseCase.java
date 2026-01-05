package com.taskRiwi.taskRiwi.Domain.port.in.Project;

import java.util.UUID;

public interface DeleteProjectUseCase {
    void execute(UUID projectId);
}