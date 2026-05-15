package com.example;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.*;

@QuarkusTest
public class UserResourceTest {

    @Test
    public void testRoot() {
        given()
                .when().get("/")
                .then()
                .statusCode(200)
                .body("ok", is(true))
                .body("service", equalTo("quarkus-java-monolithic-boilerplate"));
    }

    @Test
    public void testHealth() {
        given()
                .when().get("/health")
                .then()
                .statusCode(200)
                .body("ok", is(true))
                .body("status", equalTo("healthy"));
    }

    @Test
    public void testCreateAndGetUser() {
        var createResponse = given()
                .contentType(ContentType.JSON)
                .body(Map.of("name", "Ada Lovelace", "email", "ada@example.com"))
                .when().post("/api/v1/users")
                .then()
                .statusCode(201)
                .body("ok", is(true))
                .body("data.user.name", equalTo("Ada Lovelace"))
                .extract().jsonPath();

        UUID id = UUID.fromString(createResponse.getString("data.user.id"));

        given()
                .when().get("/api/v1/users/" + id)
                .then()
                .statusCode(200)
                .body("ok", is(true))
                .body("data.user.name", equalTo("Ada Lovelace"));
    }

    @Test
    public void testDuplicateEmailReturns409() {
        given()
                .contentType(ContentType.JSON)
                .body(Map.of("name", "Grace", "email", "grace@example.com"))
                .when().post("/api/v1/users")
                .then()
                .statusCode(201);

        given()
                .contentType(ContentType.JSON)
                .body(Map.of("name", "Grace2", "email", "grace@example.com"))
                .when().post("/api/v1/users")
                .then()
                .statusCode(409);
    }

    @Test
    public void testUpdateUser() {
        var createResponse = given()
                .contentType(ContentType.JSON)
                .body(Map.of("name", "Old Name", "email", "old@example.com"))
                .when().post("/api/v1/users")
                .then()
                .statusCode(201)
                .extract().jsonPath();

        UUID id = UUID.fromString(createResponse.getString("data.user.id"));

        given()
                .contentType(ContentType.JSON)
                .body(Map.of("name", "New Name"))
                .when().patch("/api/v1/users/" + id)
                .then()
                .statusCode(200)
                .body("ok", is(true))
                .body("data.user.name", equalTo("New Name"));
    }

    @Test
    public void testDeleteUser() {
        var createResponse = given()
                .contentType(ContentType.JSON)
                .body(Map.of("name", "To Delete", "email", "delete@example.com"))
                .when().post("/api/v1/users")
                .then()
                .statusCode(201)
                .extract().jsonPath();

        UUID id = UUID.fromString(createResponse.getString("data.user.id"));

        given()
                .when().delete("/api/v1/users/" + id)
                .then()
                .statusCode(204);

        given()
                .when().get("/api/v1/users/" + id)
                .then()
                .statusCode(404);
    }
}
