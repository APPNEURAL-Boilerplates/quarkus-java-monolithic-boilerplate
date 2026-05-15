package com.example;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.time.Instant;
import java.util.Map;

@Path("/health")
public class HealthResource {

    private final Instant startedAt = Instant.now();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Map<String, Object> health() {
        return Map.of(
                "ok", true,
                "status", "healthy",
                "uptime_seconds", java.time.Duration.between(startedAt, Instant.now()).getSeconds()
        );
    }
}
