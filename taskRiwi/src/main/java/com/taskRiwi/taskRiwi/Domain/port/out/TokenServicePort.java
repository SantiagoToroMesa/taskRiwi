package com.taskRiwi.taskRiwi.Domain.port.out;

import java.util.UUID;

public interface TokenServicePort {

    String generateToken(UUID userId);

    UUID validateAndGetUserId(String token);
}
