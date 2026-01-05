package com.taskRiwi.taskRiwi.infrastructure.controller.dto;

public record UpdateTaskRequest(
        @io.swagger.v3.oas.annotations.media.Schema(example = "Nuevo título de la tarea")
        String title
) {}