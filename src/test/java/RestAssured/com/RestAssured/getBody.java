package RestAssured.com.RestAssured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class getBody {
	
	@Test
	public void getbody() {
		
		//creating a response for response Interface
		Response response;
		// Make a request to the server by specifying the method Type and the method URL.
		// This will return the Response from the server. Store the response in a reference variable created above.
		response = RestAssured.get("https://dummyjson.com/products/1");
		//print the message body of the response received from the server
		String responseBody = response.getBody().asString();
		
		System.out.println("Response Body is : "+ responseBody);
		
		//extracting a single field from the body
		
		JsonPath json = response.jsonPath();
		
		int id = json.getInt("id");
		String title = json.getString("title");
		float price = json.getFloat("price");
		float discountPercentage = json.getFloat("discountPercentage");
		
		String firstReviwer = json.getString("reviews[0].reviewerName");
		
		System.out.println(" id : "+ id +" title : "+ title +" price : "+ price +" discountPercentage : "+ discountPercentage +" firstReviwer : "+ firstReviwer);
		
	}

}
