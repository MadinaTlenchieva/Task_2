package tests;

import base.BaseTest;
import client.UserClient;
import client.OrderClient;
import model.User;
import org.junit.After;
import org.junit.Test;
import utils.RandomData;

import java.util.Arrays;
import java.util.Collections;

import static io.restassured.RestAssured.given;

public class OrderTests extends BaseTest {

    UserClient userClient = new UserClient();
    OrderClient orderClient = new OrderClient();

    String token;

    @After
    public void deleteUser() {
        if (token != null) {
            userClient.delete(token);
        }
    }

    private String getIngredientId() {
        return given()
                .get("ingredients")
                .then()
                .extract()
                .path("data[0]._id");
    }

    @Test
    public void createOrderWithAuth() {
        User user = new User(RandomData.email(), "123456", "Test");

        token = userClient.create(user)
                .then()
                .extract()
                .path("accessToken");

        String ingredientId = getIngredientId();

        orderClient.create(token, Arrays.asList(ingredientId))
                .then()
                .statusCode(200);
    }

    @Test
    public void createOrderWithoutIngredients() {
        orderClient.create(null, Collections.emptyList())
                .then()
                .statusCode(400);
    }

    @Test
    public void createOrderWrongHash() {
        orderClient.create(null, Arrays.asList("wrong_hash"))
                .then()
                .statusCode(org.hamcrest.Matchers.anyOf(
                        org.hamcrest.Matchers.is(400),
                        org.hamcrest.Matchers.is(500)
                ));
    }

    @Test
    public void getOrdersWithAuth() {
        User user = new User(RandomData.email(), "123456", "Test");

        token = userClient.create(user)
                .then()
                .extract()
                .path("accessToken");

        orderClient.get(token)
                .then()
                .statusCode(200);
    }

    @Test
    public void getOrdersWithoutAuth() {
        orderClient.get(null)
                .then()
                .statusCode(401);
    }
}