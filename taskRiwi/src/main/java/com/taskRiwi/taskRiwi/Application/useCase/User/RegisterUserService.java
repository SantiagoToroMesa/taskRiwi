package com.taskRiwi.taskRiwi.Application.useCase.User;

import com.taskRiwi.taskRiwi.Application.useCase.Command.RegisterUserCommand;
import com.taskRiwi.taskRiwi.Domain.model.User;
import com.taskRiwi.taskRiwi.Domain.port.in.User.RegisterUserUseCase;
import com.taskRiwi.taskRiwi.Domain.port.out.UserRepositoryPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RegisterUserService implements RegisterUserUseCase {

    private final UserRepositoryPort userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserService(
            UserRepositoryPort userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void register(RegisterUserCommand command) {

        User user = new User(
                UUID.randomUUID(),
                command.username(),
                command.email(),
                passwordEncoder.encode(command.password())
        );

        userRepository.save(user);
    }
}
