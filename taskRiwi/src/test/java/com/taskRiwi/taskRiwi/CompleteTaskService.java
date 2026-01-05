package com.taskRiwi.taskRiwi;

import com.taskRiwi.taskRiwi.Application.useCase.Task.CompleteTaskService;
import com.taskRiwi.taskRiwi.Domain.model.Task;
import com.taskRiwi.taskRiwi.Domain.port.out.*;
import com.taskRiwi.taskRiwi.infrastructure.exception.BadRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompleteTaskServiceTest {

    @Mock private TaskRepositoryPort taskRepository;
    @Mock private ProjectRepositoryPort projectRepository;
    @Mock private CurrentUserPort currentUserPort;
    @Mock private AuditLogPort auditLogPort; // Asegúrate de inyectarlos en el constructor de tu Service real
    @Mock private NotificationPort notificationPort;

    @InjectMocks private CompleteTaskService completeTaskService;

    @Test
    void CompleteTask_AlreadyCompleted_ShouldFail() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        Task completedTask = new Task(taskId, UUID.randomUUID(), "Title", true, false);

        when(currentUserPort.getCurrentUserId()).thenReturn(userId);
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(completedTask));

        // Act & Assert
        assertThrows(BadRequestException.class, () -> completeTaskService.execute(taskId));
    }

    @Test
    void CompleteTask_ShouldGenerateAuditAndNotification() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        UUID projectId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        Task task = new Task(taskId, projectId, "Doing homework", false, false);

        when(currentUserPort.getCurrentUserId()).thenReturn(userId);
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        when(projectRepository.existsByIdAndOwnerId(projectId, userId)).thenReturn(true);

        // Act
        completeTaskService.execute(taskId);

        // Assert
        assertTrue(task.isCompleted());
        verify(taskRepository).save(task);
        // Estas verificaciones corresponden al requisito de auditoría y notificación
        // Si tu service actual no los tiene, agrégalos para pasar esta prueba.
        verify(auditLogPort).register(eq("TASK_COMPLETED"), eq(taskId));
        verify(notificationPort).send(contains("completed"));
    }
}