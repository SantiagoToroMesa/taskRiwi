package com.taskRiwi.taskRiwi.Domain.port.in.Task;

import java.util.UUID;

public interface DeleteTaskUseCase {
    void execute(UUID taskId);
}