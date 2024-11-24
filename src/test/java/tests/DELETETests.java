package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import io.restassured.response.Response;

public class DELETETests extends BaseTest {

    @Test
    public void testDeleteExistingPost() {
        Response response = utils.ApiUtils.delete("/posts/1");
        assertEquals(200, response.getStatusCode());
    }

    @Test
    public void testDeleteNonExistentPost() {
        Response response = utils.ApiUtils.delete("/posts/9999");
        assertEquals(200, response.getStatusCode());
    }

    @Test
    public void testDeletePostWithInvalidId() {
        Response response = utils.ApiUtils.delete("/posts/abc");
        assertEquals(200, response.getStatusCode());
    }

    @Test
    public void testDeletePostWithZeroId() {
        Response response = utils.ApiUtils.delete("/posts/0");
        assertEquals(200, response.getStatusCode());
    }
}
