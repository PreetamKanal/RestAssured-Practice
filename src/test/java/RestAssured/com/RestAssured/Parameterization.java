package RestAssured.com.RestAssured;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;


public class Parameterization {
	
	//Parameterization to read the data from the file and push it into web service
	
	/**
	 * Apache POI lets Java read Excel files. We store test data (like product ids) in Excel,
	 *  read it in code, and feed it to REST Assured, so one test runs for many inputs. 
	 *  This is called data-driven testing.
	 * @throws IOException 
	 */
	
	@Test
	public void parameter() throws IOException {
		
		
		//Path from where the excel file has to be read
		String path = "C:\\Users\\PREETAM\\OneDrive\\Desktop\\RestAssured\\TestData.xlsx";
		
		//File input stream which needs the input as the file location
		FileInputStream fis = new FileInputStream(path);
		//Workbook reference of the excel file
		XSSFWorkbook workbook= new XSSFWorkbook(fis);
		//Sheet which needs to be accessed from within the workbook
		XSSFSheet sheet = workbook.getSheetAt(0);
		//Count the number of rows
		int rowcount = sheet.getLastRowNum()-sheet.getFirstRowNum();
		System.out.println(" Row count: "+ rowcount);
		
		
		//Iterate the names
		for(int i=1; i<=rowcount; i++) {
			
			int id= (int) sheet.getRow(i).getCell(0).getNumericCellValue();
			String name= sheet.getRow(i).getCell(1).getStringCellValue();
			System.out.println("id: "+ id+" name: "+name);
		}
		
		workbook.close();
		fis.close();
	}

}
