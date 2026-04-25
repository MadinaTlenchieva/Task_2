package base;
import io.restassured.RestAssured;
import org.junit.Before;

public class BaseTest {
    protected final String BASE_URL = "https://stellarburgers.education-services.ru/api/";

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }
}