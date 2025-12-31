package Testng;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExcelIntegrate2 
{

	public static void main(String[] args) throws IOException
	{
		String filelocation ="./ExcelIntegrate/ExcelIntegrate.xlsx";
		XSSFWorkbook workbook = new  XSSFWorkbook(filelocation);
		XSSFSheet sheet=workbook.getSheetAt(0);
		for (int i = 1; i < 3; i++) {
			XSSFRow row = sheet.getRow(i);
			for (int j = 0; j < 2; j++) {
				XSSFCell cell = row.getCell(j);
				String value = cell.getStringCellValue();
				System.out.println(value);
				WebDriver s=new ChromeDriver();
				s.get("https://www.selenium.dev/selenium/web/web-form.html");
				s.findElement(By.id("my-text-id")).sendKeys(value);

}
}
	}
}
