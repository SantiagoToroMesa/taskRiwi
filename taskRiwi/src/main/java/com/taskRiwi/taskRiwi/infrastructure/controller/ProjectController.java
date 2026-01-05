package com.taskRiwi.taskRiwi.infrastructure.controller;

import com.taskRiwi.taskRiwi.Application.useCase.Command.CreateProjectCommand;
import com.taskRiwi.taskRiwi.Domain.model.Project;
import com.taskRiwi.taskRiwi.Domain.port.in.Project.ActivateProjectUseCase; // Nuevo import
import com.taskRiwi.taskRiwi.Domain.port.in.Project.CreateProjectUseCase;
import com.taskRiwi.taskRiwi.Domain.port.in.Project.DeleteProjectUseCase;
import com.taskRiwi.taskRiwi.Domain.port.in.Project.GetProjectsByIdUseCase;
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
@RequestMapping("/api/projects")
@Tag(name = "Projects", description = "Operations related to project management")
@SecurityRequirement(name = "bearerAuth")
public class ProjectController {

    private final CreateProjectUseCase createProjectUseCase;
    private final GetProjectsByIdUseCase getMyProjectsUseCase;
    private final ActivateProjectUseCase activateProjectUseCase;
    private final DeleteProjectUseCase deleteProjectUseCase;

    public ProjectController(
            CreateProjectUseCase createProjectUseCase,
            GetProjectsByIdUseCase getMyProjectsUseCase,
            ActivateProjectUseCase activateProjectUseCase, DeleteProjectUseCase deleteProjectUseCase
    ) {
        this.createProjectUseCase = createProjectUseCase;
        this.getMyProjectsUseCase = getMyProjectsUseCase;
        this.activateProjectUseCase = activateProjectUseCase;
        this.deleteProjectUseCase = deleteProjectUseCase;
    }

    @PostMapping
    @Operation(summary = "Create a new project", description = "Creates a project in DRAFT status for the authenticated user.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Project created successfully"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "403", description = "Forbidden")
    })
    public ResponseEntity<Map<String, UUID>> createProject(@RequestBody CreateProjectCommand command) {
        UUID projectId = createProjectUseCase.create(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("projectId", projectId));
    }

    @GetMapping
    @Operation(summary = "Get my projects", description = "Returns a list of projects belonging to the authenticated user.")
    public ResponseEntity<List<Project>> getMyProjects() {
        List<Project> projects = getMyProjectsUseCase.findByOwnerId();
        return ResponseEntity.ok(projects);
    }

    @PatchMapping("/{projectId}/activate")
    @Operation(summary = "Activate a project", description = "Changes project status to ACTIVE. Requires at least one active task.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Project activated successfully"),
            @ApiResponse(responseCode = "400", description = "Bad Request - No tasks found or project already active"),
            @ApiResponse(responseCode = "403", description = "Forbidden - Not the project owner"),
            @ApiResponse(responseCode = "404", description = "Not Found - Project does not exist")
    })
    public ResponseEntity<Void> activateProject(@PathVariable UUID projectId) {
        activateProjectUseCase.execute(projectId);
        return ResponseEntity.noContent().build(); // Retorna 204 No Content
    }

    @DeleteMapping("/{projectId}")
    @Operation(summary = "Soft delete a project")
    public ResponseEntity<Void> deleteProject(@PathVariable UUID projectId) {
        deleteProjectUseCase.execute(projectId);
        return ResponseEntity.noContent().build();
    }

}