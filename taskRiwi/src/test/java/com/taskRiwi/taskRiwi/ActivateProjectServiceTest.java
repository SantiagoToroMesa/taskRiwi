package com.taskRiwi.taskRiwi;

import com.taskRiwi.taskRiwi.Application.useCase.Project.ActivateProjectService;
import com.taskRiwi.taskRiwi.Domain.model.Project;
import com.taskRiwi.taskRiwi.Domain.port.out.*;
import com.taskRiwi.taskRiwi.Domain.valueObject.ProjectStatus;
import com.taskRiwi.taskRiwi.infrastructure.exception.BadRequestException;
import com.taskRiwi.taskRiwi.infrastructure.exception.ForbiddenException;
import org.junit.jupiter.api.BeforeEach;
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
class ActivateProjectServiceTest {

    @Mock private ProjectRepositoryPort projectRepository;
    @Mock private TaskRepositoryPort taskRepository;
    @Mock private CurrentUserPort currentUserPort;
    @Mock private AuditLogPort auditLogPort;
    @Mock private NotificationPort notificationPort;

    @InjectMocks private ActivateProjectService activateProjectService;

    private UUID projectId;
    private UUID ownerId;
    private Project draftProject;

    @BeforeEach
    void setUp() {
        projectId = UUID.randomUUID();
        ownerId = UUID.randomUUID();
        draftProject = new Project(projectId, ownerId, "Test Project", ProjectStatus.DRAFT, false);
    }

    @Test
    void ActivateProject_WithTasks_ShouldSucceed() {
        // Arrange
        when(currentUserPort.getCurrentUserId()).thenReturn(ownerId);
        when(projectRepository.findById(projectId)).thenReturn(Optional.of(draftProject));
        when(taskRepository.countByProjectIdAndDeletedFalse(projectId)).thenReturn(1L);

        // Act
        activateProjectService.execute(projectId);

        // Assert
        assertEquals(ProjectStatus.ACTIVE, draftProject.getStatus());
        verify(projectRepository).save(draftProject);
        verify(auditLogPort).register(eq("PROJECT_ACTIVATED"), eq(projectId));
        verify(notificationPort).send(anyString());
    }

    @Test
    void ActivateProject_WithoutTasks_ShouldFail() {
        // Arrange
        when(currentUserPort.getCurrentUserId()).thenReturn(ownerId);
        when(projectRepository.findById(projectId)).thenReturn(Optional.of(draftProject));
        when(taskRepository.countByProjectIdAndDeletedFalse(projectId)).thenReturn(0L);

        // Act & Assert
        assertThrows(BadRequestException.class, () -> activateProjectService.execute(projectId));
        verify(projectRepository, never()).save(any());
    }

    @Test
    void ActivateProject_ByNonOwner_ShouldFail() {
        // Arrange
        UUID strangerId = UUID.randomUUID();
        when(currentUserPort.getCurrentUserId()).thenReturn(strangerId);
        when(projectRepository.findById(projectId)).thenReturn(Optional.of(draftProject));

        // Act & Assert
        assertThrows(ForbiddenException.class, () -> activateProjectService.execute(projectId));
    }
}