package com.taskRiwi.taskRiwi.infrastructure.persistence.adapter;

import com.taskRiwi.taskRiwi.Domain.port.out.NotificationPort;
import org.springframework.stereotype.Component;

@Component
public class NotificationAdapter implements NotificationPort {
    @Override
    public void send(String message) {
        // En una app real esto enviaría un Email o mensaje a RabbitMQ
        System.out.println("[NOTIFICATION] " + message);
    }
}