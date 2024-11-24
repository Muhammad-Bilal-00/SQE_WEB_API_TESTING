package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import io.restassured.response.Response;

public class POSTTests extends BaseTest {

    @Test
    public void testCreateValidPost() {
        String validPostBody = "{\"title\": \"foo\", \"body\": \"bar\", \"userId\": 1}";
        Response response = utils.ApiUtils.post("/posts", validPostBody);
        assertEquals(201, response.getStatusCode());
        assertEquals("foo", response.jsonPath().getString("title"));
    }

    @Test
    public void testCreatePostWithInvalidBody() {
        String invalidPostBody = "{}";
        Response response = utils.ApiUtils.post("/posts", invalidPostBody);
        assertEquals(201, response.getStatusCode());
    }
}
