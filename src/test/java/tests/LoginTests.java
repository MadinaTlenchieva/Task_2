package tests;
import base.BaseTest;
import client.UserClient;
import model.User;
import org.junit.Test;
import utils.RandomData;
import static org.hamcrest.Matchers.*;

public class LoginTests extends BaseTest {

    UserClient client = new UserClient();

    @Test
    public void loginSuccess() {
        User user = new User(RandomData.email(), "123456", "Test");

        client.create(user);

        client.login(user)
                .then()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    public void loginWrong() {
        User user = new User("wrong@mail.com", "123", "Test");

        client.login(user)
                .then()
                .statusCode(401);
    }
}