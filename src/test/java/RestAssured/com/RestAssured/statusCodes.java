package RestAssured.com.RestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class statusCodes {

	/**
	 * Reads the status code of the response as an int (200 = OK).
	 * Asserts that it equals 200 so the test fails on any other code.
	 */
	
	@Test
	public void getStatusCode() {
		Response response = RestAssured.get("https://dummyjson.com/products/1");
		int statuscode = response.getStatusCode();
		System.out.println(statuscode);
		
		Assert.assertEquals(statuscode, 200);
	}
	
	/**
	 * Reads the full status line: protocol, code and message.
	 * Expected: HTTP/1.1 200 OK.
	 */
	
	@Test
	public void getStatusLine() {
		Response response= RestAssured.get("https://dummyjson.com/products/1");
		
		String statusline = response.getStatusLine();
		System.out.println(statusline);
	}
	
	
	/**
	 * Requests a product id that does not exist.
	 * Expected: status code 404 and status line HTTP/1.1 404 Not Found.
	 */
	@Test
	public void printStatusFor404() {
	    Response response = RestAssured.get("https://dummyjson.com/products/99999");

	    System.out.println("Status code: " + response.getStatusCode());
	    System.out.println("Status line: " + response.getStatusLine());

	    Assert.assertEquals(response.getStatusCode(), 404);
	}
	
	
	@Test
	public void failedstatusline() {
		Response response = RestAssured.get("https://dummyjson.com/products/99999");
		
		String line = response.getStatusLine();
		System.out.println(line);
	}
}
