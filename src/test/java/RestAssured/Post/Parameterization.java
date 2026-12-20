package RestAssured.Post;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Parameterization {
	
	@SuppressWarnings("unchecked")
	@Test
	public void parameter() throws IOException {
		
		Response response;
		RestAssured.baseURI ="https://dummyjson.com";
		
		// Get the RequestSpecification of the request that you want to sent to the server
        RequestSpecification request = RestAssured.given();
		// Add a header stating the Request body is a JSON
		request.header("Content-Type", "application/json");
		// Create an object for JSONObject class
		JSONObject requestParams = new JSONObject();
		
		
		FileInputStream fis = new FileInputStream("C:\\Users\\PREETAM\\OneDrive\\Desktop\\RestAssured\\PostData.xlsx");
		XSSFWorkbook wb= new XSSFWorkbook(fis);
		XSSFSheet sheet= wb.getSheetAt(0);
		
		int rowcount = sheet.getLastRowNum()-sheet.getFirstRowNum();
		System.out.println(rowcount);
		
		//// Iterate the rows of excel sheet
		for(int i=1; i<=rowcount; i++) {
			// We can add key-Value pairs using put method
			 String title = sheet.getRow(i).getCell(0).getStringCellValue();
	            int price = (int) sheet.getRow(i).getCell(1).getNumericCellValue();

	            requestParams.put("title", title);
	            requestParams.put("price", price);

	            request.body(requestParams.toJSONString());

	            response = request.post("/products/add");

	            System.out.println(title + " -> " + response.getStatusCode());
	            Assert.assertEquals(response.getStatusCode(), 201);
	            Assert.assertEquals(response.jsonPath().getString("title"), title);
	        }

	        wb.close();
	        fis.close();
	}

}
