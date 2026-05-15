package com.example;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import java.util.Map;

@Path("/")
public class RootResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Map<String, Object> root() {
        return Map.of(
                "ok", true,
                "service", "quarkus-java-monolithic-boilerplate",
                "version", "0.1.0",
                "endpoints", List.of(
                        "GET /health",
                        "GET /api/v1/users",
                        "POST /api/v1/users",
                        "GET /api/v1/users/{id}",
                        "PATCH /api/v1/users/{id}",
                        "DELETE /api/v1/users/{id}"
                )
        );
    }
}
