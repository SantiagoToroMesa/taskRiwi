package com.taskRiwi.taskRiwi.Domain.port.in.Project;

import java.util.UUID;

public interface ActivateProjectUseCase {
    void execute(UUID projectId);
}
