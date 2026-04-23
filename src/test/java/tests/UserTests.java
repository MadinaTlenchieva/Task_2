package tests;
import base.BaseTest;
import client.UserClient;
import model.User;
import org.junit.Test;
import utils.RandomData;
import static org.hamcrest.Matchers.*;

public class UserTests extends BaseTest {

    UserClient client = new UserClient();

    @Test
    public void createUniqueUser() {
        User user = new User(RandomData.email(), "123456", "Test");

        client.create(user)
                .then()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    public void createExistingUser() {
        User user = new User(RandomData.email(), "123456", "Test");

        client.create(user);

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