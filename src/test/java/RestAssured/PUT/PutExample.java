package RestAssured.PUT;

import org.json.JSONException;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PutExample {

    /**
     * Replaces post 1 with a complete new version using PUT.
     * Expects 200 and the new values echoed back.
     */
    @Test
    public void putUpdate() throws JSONException {

        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // The complete new state of the record
        JSONObject body = new JSONObject();
        body.put("id", 1);
        body.put("title", "Updated title");
        body.put("body", "Updated body text");
        body.put("userId", 1);

        RequestSpecification request = RestAssured.given();
        request.header("Content-Type", "application/json");
        request.header("Accept", "application/json");
        request.body(body.toString());

        // The id in the path says WHICH record; the body says WHAT it becomes
        Response response = request.put("/posts/1");

        System.out.println(response.getStatusCode());
        System.out.println(response.getBody().asString());

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("title"), "Updated title");
        Assert.assertEquals(response.jsonPath().getString("body"), "Updated body text");
        Assert.assertEquals(response.jsonPath().getInt("userId"), 1);
    }

    /**
     * Sends the same PUT twice. Idempotent: both responses must be identical.
     */
    @Test
    public void putTwiceGivesSameResult() throws JSONException {

        JSONObject body = new JSONObject();
        body.put("id", 1);
        body.put("title", "Same title");
        body.put("body", "Same body");
        body.put("userId", 1);

        Response first = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(body.toString())
                .put("https://jsonplaceholder.typicode.com/posts/1");

        Response second = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(body.toString())
                .put("https://jsonplaceholder.typicode.com/posts/1");

        Assert.assertEquals(second.getStatusCode(), first.getStatusCode());
        Assert.assertEquals(second.getBody().asString(), first.getBody().asString());
    }
}