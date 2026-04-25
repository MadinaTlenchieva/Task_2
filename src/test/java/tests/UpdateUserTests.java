package tests;

import base.BaseTest;
import client.UserClient;
import model.User;
import org.junit.After;
import org.junit.Test;
import utils.RandomData;

public class UpdateUserTests extends BaseTest {

    UserClient client = new UserClient();
    String token; // ✅ поле класса

    @After
    public void deleteUser() {
        if (token != null) {
            client.delete(token); // ✅ удаление пользователя
        }
    }

    @Test
    public void updateWithAuth() {
        User user = new User(RandomData.email(), "123456", "Test");

        token = client.create(user) // ✅ НЕ String token =
                .then()
                .extract()
                .path("accessToken");

        User updated = new User(user.email, user.password, "NewName");

        client.update(token, updated)
                .then()
                .statusCode(200);
    }

    @Test
    public void updateWithoutAuth() {
        User user = new User(RandomData.email(), "123456", "Test");

        client.update("", user)
                .then()
                .statusCode(401);
    }
}