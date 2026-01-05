package com.taskRiwi.taskRiwi.infrastructure.controller;

import com.taskRiwi.taskRiwi.Application.useCase.Command.LoginUserCommand;
import com.taskRiwi.taskRiwi.Application.useCase.Command.RegisterUserCommand;
import com.taskRiwi.taskRiwi.Domain.port.in.User.LoginUserUseCase;
import com.taskRiwi.taskRiwi.Domain.port.in.User.RegisterUserUseCase;
import com.taskRiwi.taskRiwi.infrastructure.controller.dto.LoginRequest;
import com.taskRiwi.taskRiwi.infrastructure.controller.dto.RegisterRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller responsible for user authentication.
 * Provides endpoints for new user registration and secure login.
 */
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Endpoints for user management and security access")
public class AuthController {

    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUserUseCase loginUserUseCase;

    public AuthController(RegisterUserUseCase registerUserUseCase,
                          LoginUserUseCase loginUserUseCase) {
        this.registerUserUseCase = registerUserUseCase;
        this.loginUserUseCase = loginUserUseCase;
    }

    /**
     * Registers a new user in the system.
     *
     * @param request DTO containing the username, email, and password.
     * @return ResponseEntity with HTTP 200 OK status if registration is successful.
     */
    @Operation(
            summary = "Register a new user",
            description = "Creates a new user account based on the provided username, email, and password."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User successfully registered"),
            @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
            @ApiResponse(responseCode = "409", description = "User or email already exists", content = @Content)
    })
    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest request) {

        RegisterUserCommand command = new RegisterUserCommand(
                request.username(),
                request.email(),
                request.password()
        );

        registerUserUseCase.register(command);

        return ResponseEntity.ok().build();
    }

    /**
     * Authenticates a user and generates an access token.
     *
     * @param request DTO containing user credentials (email and password).
     * @return ResponseEntity containing the generated JWT token in the body.
     */
    @Operation(
            summary = "Login user",
            description = "Validates user credentials and returns a JWT token if successful."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully authenticated",
                    content = @Content(schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "401", description = "Invalid credentials", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {

        LoginUserCommand command = new LoginUserCommand(
                request.email(),
                request.password()
        );
        String token = loginUserUseCase.login(command);

        return ResponseEntity.ok(token);
    }
}