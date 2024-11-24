package tests;

import static io.restassured.RestAssured.baseURI;

import org.junit.jupiter.api.BeforeAll;

public class BaseTest {
    @BeforeAll
    public static void setup() {
        baseURI = config.Config.BASE_URL;
    }
}
