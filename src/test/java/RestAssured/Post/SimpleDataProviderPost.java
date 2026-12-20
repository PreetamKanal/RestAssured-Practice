package RestAssured.Post;

import org.json.JSONException;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class SimpleDataProviderPost {

    // Each inner { } is one row = one test run
    @DataProvider(name = "productData")
    public Object[][] getData() {
        return new Object[][] {
            { "Phone", 500 },
            { "Laptop", 900 },
            { "Earbuds", 150 }
        };
    }

    // Runs once per row; parameters match the column order and types
    @Test(dataProvider = "productData")
    public void postProduct(String title, int price) throws JSONException {

        JSONObject body = new JSONObject();
        body.put("title", title);
        body.put("price", price);

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(body.toString())
                .post("https://jsonplaceholder.typicode.com/posts");

        System.out.println(title + " -> " + response.getStatusCode());

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertEquals(response.jsonPath().getString("title"), title);
        Assert.assertEquals(response.jsonPath().getInt("price"), price);
    }
}