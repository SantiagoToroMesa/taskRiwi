package com.taskRiwi.taskRiwi.infrastructure.persistence.adapter;

import com.taskRiwi.taskRiwi.Domain.port.out.AuditLogPort;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AuditLogAdapter implements AuditLogPort {
    @Override
    public void register(String action, UUID entityId) {
        // En una app real esto iría a una tabla 'audit_logs'
        System.out.println("[AUDIT] Action: " + action + " | Entity: " + entityId);
    }
}