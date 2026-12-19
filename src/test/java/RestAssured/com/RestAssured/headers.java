package RestAssured.com.RestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class headers {
	
	@Test
	public void printHeaders() {
		Response response = RestAssured.get("https://dummyjson.com/products/1");
		// Get all the headers, return value is of type Headers.
		Headers allheader = response.getHeaders();
		
		for(Header header: allheader) {
			System.out.println("Key: "+ header.getName()+" value: "+ header.getValue());
		}
		
	}
	
	@Test
	public void printSingleHeader() {
		Response response = RestAssured.get("https://dummyjson.com/products/1");
		// Reader header is passed with exact header name as argument.
		// In the below line,we will get header named "Content-Type"
		String contentType = response.getHeader("Content-Type");
		System.out.println("content-Type Value: "+ contentType);
		
		Assert.assertEquals(response.getHeader("Content-Type"), "application/json; charset=utf-8");
		
		//the same value, which proves the name is case insensitive.
	    System.out.println("Lowercase    : " + response.getHeader("content-type"));

	    //null
	    System.out.println("Missing      : " + response.getHeader("X-Nope"));

	}

}
