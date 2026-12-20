package RestAssured.Post;

import org.json.JSONException;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class NestedJsonPost {

    /**
     * Builds a nested JSON (Contact inside the main object) and POSTs it.
     * Expects 201 and the same name and designation echoed back.
     */
    @Test
    public void postNestedJson() throws JSONException {

        // Outer box
        JSONObject parameters = new JSONObject();
        parameters.put("name", "John");
        parameters.put("Designation", "Test Engineer");
        parameters.put("id", 100);

        // Inner box
        JSONObject details = new JSONObject();
        details.put("Official Number", 1234567890);
        details.put("Personal Number", 1234567891);
        details.put("Land line", 223344);
        details.put("Email id", "abc@gmail.com");

        // Put the inner box into the outer box
        parameters.put("Contact", details);

        System.out.println("Request body: " + parameters.toString());

        // Build and send the request
        RequestSpecification request = RestAssured.given();
        request.header("Content-Type", "application/json");
        request.body(parameters.toString());

        Response response = request.post("https://jsonplaceholder.typicode.com/posts");

        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Response body: " + response.getBody().asString());

        // Validate
        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertEquals(response.jsonPath().getString("name"), "John");
        Assert.assertEquals(response.jsonPath().getString("Designation"), "Test Engineer");
    }
}