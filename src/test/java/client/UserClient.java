package client;

import io.restassured.response.Response;
import model.User;

import static io.restassured.RestAssured.given;

public class UserClient {

    public Response create(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .post("auth/register");
    }

    public Response login(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .post("auth/login");
    }

    public Response update(String token, User user) {
        return given()
                .header("Authorization", token)
                .header("Content-type", "application/json")
                .body(user)
                .patch("auth/user");
    }

    public Response delete(String token) {
        return given()
                .header("Authorization", token)
                .delete("auth/user");
    }
}