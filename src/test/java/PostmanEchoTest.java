import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostmanEchoTest {

    @Test
    public void testPostmanEcho() {
        given()
                .baseUri("https://postman-echo.com")
                .body("some data") // отправляемые данные
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("data", equalTo("wrong data"));
    }
}