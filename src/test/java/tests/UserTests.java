package tests;

import base.BaseTest;
import client.UserClient;
import model.User;
import org.junit.After;
import org.junit.Test;
import utils.RandomData;

import static org.hamcrest.Matchers.*;

public class UserTests extends BaseTest {

    UserClient client = new UserClient();
    String token;

    @After
    public void deleteUser() {
        if (token != null) {
            client.delete(token);
        }
    }

    @Test
    public void createUniqueUser() {
        User user = new User(RandomData.email(), "123456", "Test");

        token = client.create(user)
                .then()
                .extract()
                .path("accessToken");

        // Проверяем успешный ответ
        client.login(user)
                .then()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    public void createExistingUser() {
        User user = new User(RandomData.email(), "123456", "Test");

        token = client.create(user)
                .then()
                .extract()
                .path("accessToken");

        client.create(user)
                .then()
                .statusCode(403);
    }

    @Test
    public void createWithoutPassword() {
        User user = new User(RandomData.email(), null, "Test");

        client.create(user)
                .then()
                .statusCode(403);
    }
}