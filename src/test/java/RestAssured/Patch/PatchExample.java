package RestAssured.Patch;

import org.json.JSONException;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PatchExample {

    /**
     * Changes only the title of post 1 with PATCH.
     * Expects 200, the new title, and the other fields left untouched.
     */
    @Test
    public void patchOneField() throws JSONException {

        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // Partial body: only the field we want to change
        JSONObject body = new JSONObject();
        body.put("title", "Patched title");

        RequestSpecification request = RestAssured.given();
        request.header("Content-Type", "application/json");
        request.header("Accept", "application/json");
        request.body(body.toString());

        Response response = request.patch("/posts/1");

        System.out.println(response.getStatusCode());
        System.out.println(response.getBody().asString());

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("title"), "Patched title");

        // Fields we did not send are still there
        Assert.assertEquals(response.jsonPath().getInt("userId"), 1);
        Assert.assertNotNull(response.jsonPath().getString("body"));
    }

    /**
     * Calls an increment endpoint twice; the two results differ, so PATCH is not always idempotent.
     * Needs the course server, so it is disabled by default.
     */
    @Test(enabled = false)
    public void patchTwiceGivesDifferentResults() {

        RestAssured.baseURI = "http://10.81.69.75:8080/Movie-0.0.1-SNAPSHOT/movie";

        Response first = RestAssured.given()
                .queryParam("id", "Movie002")
                .patch("/increments-actors-by-1");

        Response second = RestAssured.given()
                .queryParam("id", "Movie002")
                .patch("/increments-actors-by-1");

        System.out.println("First : " + first.getBody().asString());
        System.out.println("Second: " + second.getBody().asString());

        Assert.assertEquals(first.getStatusCode(), 200);
        Assert.assertEquals(second.getStatusCode(), 200);
        Assert.assertNotEquals(second.getBody().asString(), first.getBody().asString());
    }

    // baseURI is static, so reset it for other test classes
    @AfterClass
    public void cleanUp() {
        RestAssured.reset();
    }
}