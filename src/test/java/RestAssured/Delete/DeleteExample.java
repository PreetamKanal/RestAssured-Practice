package RestAssured.Delete;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DeleteExample {

    /**
     * Deletes post 1 with DELETE and checks the status code.
     * No body or Content-Type is needed; the URI says what to delete.
     */
    @Test
    public void deletePost() {

        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        Response response = RestAssured.given().delete("/posts/1");

        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Body  : " + response.getBody().asString());

        // 200 = deleted with a body (204 would mean deleted with no content)
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    /**
     * Sends the same DELETE twice. Idempotent: the server state is the same after both.
     * A real API returns 404 the second time; this fake API stores nothing, so it returns 200.
     */
    @Test
    public void deleteTwice() {

        Response first = RestAssured.given().delete("https://jsonplaceholder.typicode.com/posts/2");
        Response second = RestAssured.given().delete("https://jsonplaceholder.typicode.com/posts/2");

        System.out.println("First : " + first.getStatusCode());
        System.out.println("Second: " + second.getStatusCode());

        Assert.assertEquals(first.getStatusCode(), 200);
        // On a real API, assert 404 here instead
        Assert.assertEquals(second.getStatusCode(), 200);
    }

    // baseURI is static, so reset it for other test classes
    @AfterClass
    public void cleanUp() {
        RestAssured.reset();
    }
}