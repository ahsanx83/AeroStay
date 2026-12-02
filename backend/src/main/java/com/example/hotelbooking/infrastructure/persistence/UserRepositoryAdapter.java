package com.example.hotelbooking.infrastructure.persistence;

import com.example.hotelbooking.application.port.out.UserRepository;
import com.example.hotelbooking.domain.model.Role;
import com.example.hotelbooking.domain.model.User;
import com.example.hotelbooking.infrastructure.persistence.entity.UserEntity;
import com.example.hotelbooking.infrastructure.persistence.repository.JpaUserRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class UserRepositoryAdapter implements UserRepository {
    private final JpaUserRepository jpa;

    public UserRepositoryAdapter(JpaUserRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpa.findByEmail(email).map(this::toDomain);
    }

    @Override
    public Optional<User> findById(UUID id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpa.existsByEmail(email);
    }

    @Override
    public User save(User user) {
        var e = new UserEntity();
        e.setId(user.getId());
        e.setFullName(user.getFullName());
        e.setEmail(user.getEmail());
        e.setPasswordHash(user.getPasswordHash());
        e.setRole(user.getRole().name());
        e.setCreatedAt(user.getCreatedAt());
        jpa.save(e);
        return user;
    }

    private User toDomain(UserEntity e) {
        return new User(e.getId(), e.getFullName(), e.getEmail(),
                e.getPasswordHash(), Role.valueOf(e.getRole()), e.getCreatedAt());
    }
}
