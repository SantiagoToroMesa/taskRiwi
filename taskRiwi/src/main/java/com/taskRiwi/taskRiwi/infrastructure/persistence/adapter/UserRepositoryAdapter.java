package com.taskRiwi.taskRiwi.infrastructure.persistence.adapter;

import com.taskRiwi.taskRiwi.Domain.model.User;
import com.taskRiwi.taskRiwi.Domain.port.out.UserRepositoryPort;
import com.taskRiwi.taskRiwi.infrastructure.mapper.UserMapper;
import com.taskRiwi.taskRiwi.infrastructure.persistence.repository.JpaUserRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final JpaUserRepository jpaRepository;

    public UserRepositoryAdapter(JpaUserRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public User save(User user) {
        return UserMapper.toDomain(
                jpaRepository.save(UserMapper.toEntity(user))
        );
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaRepository.findByEmail(email)
                .map(UserMapper::toDomain);
    }
}
