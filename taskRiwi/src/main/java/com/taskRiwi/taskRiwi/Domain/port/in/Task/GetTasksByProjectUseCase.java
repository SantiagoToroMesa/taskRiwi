package com.taskRiwi.taskRiwi.Domain.port.in.Task;

import com.taskRiwi.taskRiwi.Domain.model.Task;

import java.util.List;
import java.util.UUID;

public interface GetTasksByProjectUseCase {
    List<Task> execute(UUID projectId);
}