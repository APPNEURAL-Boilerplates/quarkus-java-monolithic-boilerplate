package com.example.modules.users;

import com.example.common.AppError;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserService {

    @Inject
    UserRepository repository;

    public List<User> list() {
        return repository.list();
    }

    public User get(UUID id) {
        return repository.get(id).orElseThrow(() -> AppError.notFound("User not found"));
    }

    public User create(User user) {
        if (user.id == null) {
            user.id = UUID.randomUUID();
        }
        user.createdAt = java.time.Instant.now();
        user.updatedAt = java.time.Instant.now();
        if (repository.emailExists(user.email)) {
            throw AppError.conflict("A user with this email already exists");
        }
        return repository.create(user);
    }

    public User update(UUID id, User update) {
        User existing = get(id);
        if (update.name != null) {
            existing.name = update.name;
        }
        if (update.email != null) {
            if (!existing.email.equalsIgnoreCase(update.email) && repository.emailExists(update.email)) {
                throw AppError.conflict("A user with this email already exists");
            }
            existing.email = update.email;
        }
        return repository.update(existing);
    }

    public void delete(UUID id) {
        get(id);
        repository.delete(id);
    }
}
