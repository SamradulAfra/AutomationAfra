package Testng;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelIntegrate {

	public static void main(String[] args) throws IOException {
		String filelocation ="./ExcelIntegrate/ExcelIntegrate.xlsx";
		XSSFWorkbook workbook = new  XSSFWorkbook(filelocation);
		XSSFSheet sheet=workbook.getSheetAt(0);
		XSSFRow row= sheet.getRow(1);
		XSSFCell cell =row.getCell(0);
		String value=cell.getStringCellValue();
		System.out.println(value);

}
}
