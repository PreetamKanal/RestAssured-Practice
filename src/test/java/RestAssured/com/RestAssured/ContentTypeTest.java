package RestAssured.com.RestAssured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ContentTypeTest {


	/**
	 * Reads the Content-Type header of the response (null if missing).
	 * Tells us the body format, e.g. application/json; charset=utf-8.
	 */
	
	
	@Test
	public void printContentType() {
		
		//Create a reference for Response interface
		Response response;
		
		// Make a request to the server by specifying the method Type and the method URL.
		// This will return the Response from the server. Store the response in a reference variable created above.
		response = RestAssured.get("https://dummyjson.com/products/1");
		
		String contentType = response.getContentType();
		System.out.println(" Content type :"+ contentType);
		
		
		
	}
	
	/**
	 * Reads the JSESSIONID cookie from the response.
	 * Prints null here because dummyjson.com sends no session cookie.
	 */
	
	@Test
	public void printSessionID() {
		
		Response response = RestAssured.get("https://dummyjson.com/products/1");
		
		String sessionID = response.getSessionId();
		System.out.println(" Session ID : "+ sessionID);
		
		System.out.println(response.getCookies());
	}
	
}
