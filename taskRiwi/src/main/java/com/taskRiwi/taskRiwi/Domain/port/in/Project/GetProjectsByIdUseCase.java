package com.taskRiwi.taskRiwi.Domain.port.in.Project;

import com.taskRiwi.taskRiwi.Domain.model.Project;

import java.util.List;

public interface GetProjectsByIdUseCase {
    List<Project> findByOwnerId();
}
