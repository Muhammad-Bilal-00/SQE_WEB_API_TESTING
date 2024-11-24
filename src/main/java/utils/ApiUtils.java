package utils;

import static io.restassured.RestAssured.given;

import io.restassured.response.Response;

public class ApiUtils {

    public static Response get(String endpoint) {
        return given()
                .baseUri(config.Config.BASE_URL)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    public static Response post(String endpoint, Object body) {
        return given()
                .baseUri(config.Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
    }

    public static Response put(String endpoint, Object body) {
        return given()
                .baseUri(config.Config.BASE_URL)
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();
    }

    public static Response delete(String endpoint) {
        return given()
                .baseUri(config.Config.BASE_URL)
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();
    }
}
