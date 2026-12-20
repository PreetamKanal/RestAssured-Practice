package RestAssured.Post;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PostWithJsonObject {

	//Think of a POST as posting a parcel: you pack the data, put a label on it, and send it to an address.
	
	@SuppressWarnings("unchecked")
	@Test
	public void PostJson() {
		
		//Creates an empty JSON box. Nothing is in it yet.
		JSONObject requestParams = new JSONObject();
		
		//Puts one item in the box: key title, value Test Product.
		requestParams.put("title", "TestProducts");
		
		//Adds a second item. The box now holds {"title":"Test Product","price":10}.
		requestParams.put("price", 10);
		
		//Starts building the request. request is like a blank form that we fill in over the next lines.
		RequestSpecification request= RestAssured.given();
		
		//The label on the parcel: "the data inside is JSON". Without it, the server may not understand the body.
		request.header("Content-Type", "application/json");
		
		//Puts the parcel contents in. toJSONString() converts the JSON box into plain text, because body() needs a String.
		request.body(requestParams.toJSONString());

		//Sends the request to the address with the POST method. The server's reply is stored in response.
	    Response response = request.post("https://dummyjson.com/products/add");

	    System.out.println(response.getStatusCode());
	    System.out.println(response.getBody().asString());
	    Assert.assertEquals(response.getStatusCode(), 201);
	}
}
