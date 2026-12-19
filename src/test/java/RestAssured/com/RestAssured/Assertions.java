package RestAssured.com.RestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Assertions {

	@Test
	public void checkAssertion() {
		
		Response response = RestAssured.get("https://dummyjson.com/products/1");
		
		int statuscode = response.getStatusCode();
		Assert.assertEquals(statuscode, 200);
		
		//Validating STATUS LINE from response
		String statusLine = response.getStatusLine();
		Assert.assertEquals(statusLine /*actual value*/, "HTTP/1.1 200 OK" /*expected value*/, "INCorrect status Line returned");
				
		//Validating CONTENT TYPE from response
		String contentType = response.getContentType();
		Assert.assertEquals(contentType /* actual value */, "application/json; charset=utf-8" /* expected value */);
		
		 String title = response.jsonPath().getString("title");
		 int id = response.jsonPath().getInt("id");

		 Assert.assertEquals(response.getStatusCode(), 200);
		 Assert.assertEquals(id, 1);
		Assert.assertEquals(title, "Essence Mascara Lash Princess", "Title mismatch");
	}
}
