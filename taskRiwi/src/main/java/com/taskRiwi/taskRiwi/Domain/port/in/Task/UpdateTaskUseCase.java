package com.taskRiwi.taskRiwi.Domain.port.in.Task;

import java.util.UUID;

public interface UpdateTaskUseCase {
    void execute(UUID taskId, String newTitle);
}