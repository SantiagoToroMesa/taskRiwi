package com.taskRiwi.taskRiwi.Application.useCase.User;

import com.taskRiwi.taskRiwi.Application.useCase.Command.LoginUserCommand;
import com.taskRiwi.taskRiwi.Domain.model.User;
import com.taskRiwi.taskRiwi.Domain.port.in.User.LoginUserUseCase;
import com.taskRiwi.taskRiwi.Domain.port.out.TokenServicePort;
import com.taskRiwi.taskRiwi.Domain.port.out.UserRepositoryPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginUserService implements LoginUserUseCase {

    private final UserRepositoryPort userRepository;
    private final TokenServicePort tokenService;
    private final PasswordEncoder passwordEncoder;

    public LoginUserService(
            UserRepositoryPort userRepository,
            TokenServicePort tokenService,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.tokenService = tokenService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String login(LoginUserCommand command) {

        User user = userRepository.findByEmail(command.email())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!passwordEncoder.matches(command.password(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        return tokenService.generateToken(user.getId());
    }
}
