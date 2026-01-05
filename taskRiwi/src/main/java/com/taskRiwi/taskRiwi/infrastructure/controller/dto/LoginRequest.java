package com.taskRiwi.taskRiwi.infrastructure.controller.dto;

public record LoginRequest(
        String email,
        String password
) {
}
