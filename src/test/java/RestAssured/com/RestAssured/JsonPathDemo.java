package RestAssured.com.RestAssured;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class JsonPathDemo {

	@Test
	public void jsonpath() {
		Response response = RestAssured.get("https://dummyjson.com/products/1");
		
		// First get the JsonPath object instance from the Response interface
		JsonPath json= response.jsonPath();
		// Then simply query the JsonPath object to get a String value of the node
		System.out.println(json.getString("title"));
		System.out.println(json.getFloat("price"));
		System.out.println(json.getInt("weight"));
		
		System.out.println(json.getString("reviews[0].rating"));

	    List<Integer> ratings = json.getList("reviews.rating");
	    System.out.println(ratings);

	    System.out.println(json.getInt("reviews.size()"));
	}
}
