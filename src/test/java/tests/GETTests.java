package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import io.restassured.response.Response;

public class GETTests extends BaseTest {

    @Test
    public void testGetPosts() {
        Response response = utils.ApiUtils.get("/posts");
        assertEquals(200, response.getStatusCode());
    }

    @Test
    public void testGetPostWithValidId() {
        int validId = 1;
        Response response = utils.ApiUtils.get("/posts/" + validId);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    public void testGetPostWithInvalidId() {
        int invalidId = 9999;
        Response response = utils.ApiUtils.get("/posts/" + invalidId);
        assertEquals(404, response.getStatusCode());
    }
}
