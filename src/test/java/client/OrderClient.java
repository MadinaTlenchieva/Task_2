package client;
import io.restassured.response.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class OrderClient {

    public Response create(String token, List<String> ingredients) {

        Map<String, Object> body = new HashMap<>();
        body.put("ingredients", ingredients);

        var request = given()
                .header("Content-type", "application/json")
                .body(body);

        if (token != null && !token.isEmpty()) {
            request.header("Authorization", token);
        }

        return request.post("orders");
    }

    public Response get(String token) {

        var request = given();

        if (token != null && !token.isEmpty()) {
            request.header("Authorization", token);
        }

        return request.get("orders");
    }
}