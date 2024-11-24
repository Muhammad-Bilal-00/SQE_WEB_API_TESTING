package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import io.restassured.response.Response;

public class PUTTests extends BaseTest {

    @Test
    public void testUpdateValidPost() {
        String updatedPostBody = "{\"id\": 1, \"title\": \"Updated title\", \"body\": \"Updated body\", \"userId\": 1}";
        Response response = utils.ApiUtils.put("/posts/1", updatedPostBody);
        assertEquals(200, response.getStatusCode());
        assertEquals("Updated title", response.jsonPath().getString("title"));
    }

    @Test
    public void testUpdateNonExistentPost() {
        String updatedPostBody = "{\"id\": 9999, \"title\": \"foo\", \"body\": \"bar\", \"userId\": 1}";
        Response response = utils.ApiUtils.put("/posts/9999", updatedPostBody);
        assertEquals(500, response.getStatusCode());
    }
}
