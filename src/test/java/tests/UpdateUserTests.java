package tests;
import base.BaseTest;
import client.UserClient;
import model.User;
import org.junit.Test;
import utils.RandomData;

public class UpdateUserTests extends BaseTest {

    UserClient client = new UserClient();

    @Test
    public void updateWithAuth() {
        User user = new User(RandomData.email(), "123456", "Test");

        String token = client.create(user)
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