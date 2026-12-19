package RestAssured.com.RestAssured;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DataProviderDemo {

	@DataProvider(name = "productIds")
    public Object[][] getData() {
        return new Object[][] {
            { 1, "Essence Mascara Lash Princess" },
            { 2, "Eyeshadow Palette with Mirror" }
        };
    }

    @Test(dataProvider = "productIds")
    public void checkProduct(int id, String name) {
        Response response = RestAssured.get("https://dummyjson.com/products/" + id);
        System.out.println(id + " : " + name + " -> " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
