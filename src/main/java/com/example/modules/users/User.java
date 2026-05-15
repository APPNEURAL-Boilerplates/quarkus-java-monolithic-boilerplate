package com.example.modules.users;

import java.time.Instant;
import java.util.UUID;

public class User {
    public UUID id;
    public String name;
    public String email;
    public Instant createdAt;
    public Instant updatedAt;

    public User() {
    }

    public User(String name, String email) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.email = email;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }
}
