package com.example.modules.users;

import com.example.common.ResponseEnvelope;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Path("/api/v1/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    UserService service;

    @GET
    public ResponseEnvelope list() {
        List<User> users = service.list();
        return ResponseEnvelope.success(Map.of("users", users));
    }

    @POST
    public Response create(User user) {
        User created = service.create(user);
        return Response.status(Response.Status.CREATED)
                .entity(ResponseEnvelope.success(Map.of("user", created)))
                .build();
    }

    @GET
    @Path("/{id}")
    public ResponseEnvelope get(@PathParam("id") UUID id) {
        User user = service.get(id);
        return ResponseEnvelope.success(Map.of("user", user));
    }

    @PATCH
    @Path("/{id}")
    public ResponseEnvelope update(@PathParam("id") UUID id, User user) {
        User updated = service.update(id, user);
        return ResponseEnvelope.success(Map.of("user", updated));
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") UUID id) {
        service.delete(id);
        return Response.noContent().build();
    }
}
