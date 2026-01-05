package com.taskRiwi.taskRiwi.Domain.model;

import java.util.UUID;

public class User {

    private final UUID id;
    private final String username;
    private final String email;
    private final String password;

    public User(UUID id, String username, String email, String password) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }

        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // Getters (sin setters)
    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
