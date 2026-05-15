package com.example.common;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

public class AppError extends WebApplicationException {
    public final String code;

    public AppError(int status, String code, String message) {
        super(message, Response.status(status).entity(
                java.util.Map.of("ok", false, "error", java.util.Map.of("code", code, "message", message))
        ).build());
        this.code = code;
    }

    public static AppError notFound(String message) {
        return new AppError(404, "NOT_FOUND", message);
    }

    public static AppError conflict(String message) {
        return new AppError(409, "CONFLICT", message);
    }

    public static AppError badRequest(String message) {
        return new AppError(400, "BAD_REQUEST", message);
    }
}
