package com.taskRiwi.taskRiwi.infrastructure.controller.dto;

public record RegisterRequest(
        String username,
        String email,
        String password
) {}


