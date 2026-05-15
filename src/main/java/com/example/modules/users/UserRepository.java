package com.example.modules.users;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class UserRepository {
    private final Map<UUID, User> users = new ConcurrentHashMap<>();

    public List<User> list() {
        return new ArrayList<>(users.values());
    }

    public Optional<User> get(UUID id) {
        return Optional.ofNullable(users.get(id));
    }

    public User create(User user) {
        users.put(user.id, user);
        return user;
    }

    public User update(User user) {
        user.updatedAt = java.time.Instant.now();
        users.put(user.id, user);
        return user;
    }

    public void delete(UUID id) {
        users.remove(id);
    }

    public boolean emailExists(String email) {
        return users.values().stream().anyMatch(u -> u.email.equalsIgnoreCase(email));
    }
}
