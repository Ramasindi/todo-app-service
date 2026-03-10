package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.*;


@QuarkusTest
public class TodoResourceTest {

    @Test
    public void testCreateTodo() {
        String body = """
        {
          "task": "Write tests",
          "completed": false
        }
        """;

        given()
                .contentType(ContentType.JSON)
                .body(body)
        .when()
                .post("/todos")
        .then()
                .statusCode(201)
                .body("task", equalTo("Write tests"))
                .body("completed", equalTo(false));
    }

    @Test
    public void testGetAllTodos() {
        given()
        .when()
                .get("/todos")
        .then()
                .statusCode(200);
    }

    @Test
    public void testGetTodoByIdNotFound() {
        given()
        .when()
                .get("/todos/9999")
        .then()
                .statusCode(404)
                .body(equalTo("Todo not found"));
    }

    @Test
    public void testUpdateTodoNotFound() {

        String body = """
        {
          "task": "Updated task",
          "completed": true
        }
        """;

        given()
                .contentType(ContentType.JSON)
                .body(body)
        .when()
                .put("/todos/9999")
        .then()
                .statusCode(404)
                .body(equalTo("Todo not found"));
    }

    @Test
    public void testDeleteTodoNotFound() {
        given()
        .when()
                .delete("/todos/9999")
        .then()
                .statusCode(404)
                .body(equalTo("Todo not found"));
    }
}