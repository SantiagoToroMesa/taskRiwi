package com.taskRiwi.taskRiwi.Domain.port.in.Task;

import java.util.UUID;

public interface CompleteTaskUseCase {
    void execute(UUID taskId);
}