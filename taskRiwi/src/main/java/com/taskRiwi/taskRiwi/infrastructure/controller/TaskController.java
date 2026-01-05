package com.taskRiwi.taskRiwi.infrastructure.controller;

import com.taskRiwi.taskRiwi.Application.useCase.Command.CreateTaskCommand;
import com.taskRiwi.taskRiwi.Domain.model.Task;
import com.taskRiwi.taskRiwi.Domain.port.in.Task.*;
import com.taskRiwi.taskRiwi.infrastructure.controller.dto.UpdateTaskRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@Tag(name = "Tasks", description = "Operations related to task management")
@SecurityRequirement(name = "bearerAuth")
public class TaskController {

    private final UpdateTaskUseCase updateTaskUseCase; // Inyectar
    private final CreateTaskUseCase createTaskUseCase;
    private final CompleteTaskUseCase completeTaskUseCase;
    private final GetTasksByProjectUseCase getTasksByProjectUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;

    public TaskController(UpdateTaskUseCase updateTaskUseCase, CreateTaskUseCase createTaskUseCase, CompleteTaskUseCase completeTaskUseCase, GetTasksByProjectUseCase getTasksByProjectUseCase, DeleteTaskUseCase deleteTaskUseCase) {
        this.updateTaskUseCase = updateTaskUseCase;
        this.createTaskUseCase = createTaskUseCase;
        this.completeTaskUseCase = completeTaskUseCase;
        this.getTasksByProjectUseCase = getTasksByProjectUseCase;
        this.deleteTaskUseCase = deleteTaskUseCase;
    }

    @PostMapping("/projects/{projectId}/tasks")
    @Operation(summary = "Create a task for a project")
    public ResponseEntity<Map<String, UUID>> createTask(
            @PathVariable UUID projectId,
            @RequestBody CreateTaskCommand command
    ) {
        CreateTaskCommand commandWithId = new CreateTaskCommand(projectId, command.title());
        UUID taskId = createTaskUseCase.execute(commandWithId);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("taskId", taskId));
    }

    @PatchMapping("/tasks/{taskId}/complete")
    @Operation(summary = "Mark a task as completed", description = "Sets the completed status to true. This action is irreversible.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Task completed successfully"),
            @ApiResponse(responseCode = "400", description = "Bad Request - Task is deleted or already completed"),
            @ApiResponse(responseCode = "403", description = "Forbidden - User is not the owner of the project"),
            @ApiResponse(responseCode = "404", description = "Not Found - Task ID does not exist")
    })
    public ResponseEntity<Void> completeTask(@PathVariable UUID taskId) {
        completeTaskUseCase.execute(taskId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/projects/{projectId}/tasks")
    @Operation(summary = "Get tasks of a project")
    public ResponseEntity<List<Task>> getTasks(@PathVariable UUID projectId) {
        return ResponseEntity.ok(getTasksByProjectUseCase.execute(projectId));
    }

    @PutMapping("/tasks/{taskId}")
    @Operation(summary = "Update task title", description = "Allows changing the title if the task is not completed.")
    public ResponseEntity<Void> updateTask(
            @PathVariable UUID taskId,
            @RequestBody UpdateTaskRequest request // 👈 Cambiado de Map a UpdateTaskRequest
    ) {
        updateTaskUseCase.execute(taskId, request.title());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/tasks/{taskId}")
    @Operation(summary = "Soft delete a task")
    public ResponseEntity<Void> deleteTask(@PathVariable UUID taskId) {
        deleteTaskUseCase.execute(taskId);
        return ResponseEntity.noContent().build();
    }
}