package RestAssured.Post;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONException;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ExcelDataProviderPost {

    // Reads Excel and returns one row of values per test run
    @DataProvider(name = "excelData")
    public Object[][] getData() throws IOException {
        FileInputStream fis = new FileInputStream("C:\\Users\\PREETAM\\OneDrive\\Desktop\\RestAssured\\PostData.xlsx");
        XSSFWorkbook wb = new XSSFWorkbook(fis);
        XSSFSheet sheet = wb.getSheetAt(0);
        DataFormatter formatter = new DataFormatter();

        int rows = sheet.getLastRowNum();          // data rows (header not counted)
        Object[][] data = new Object[rows][2];     // 2 columns: title, price

        for (int i = 1; i <= rows; i++) {
            data[i - 1][0] = formatter.formatCellValue(sheet.getRow(i).getCell(0));
            data[i - 1][1] = Integer.parseInt(formatter.formatCellValue(sheet.getRow(i).getCell(1)));
        }

        wb.close();
        fis.close();
        return data;
    }

    // Runs once per Excel row
    @Test(dataProvider = "excelData")
    public void postFromExcel(String title, int price) throws JSONException {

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