package utils;

import java.io.File;
import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readExcel {

	public static File file = new File(System.getProperty("user.dir") + "\\resources\\testData.xlsx");

	public static XSSFWorkbook workbook = null;
	public static XSSFSheet sheet = null;
	public static XSSFRow row = null;
	static String data = null;

	/* This method is used to read the values in the excel sheet */
	public static String readExcelfile(int i, int j) throws InvalidFormatException, IOException {

		workbook = new XSSFWorkbook(file);
		sheet = workbook.getSheet("Sheet1");
		row = sheet.getRow(i);
		data = String.valueOf(row.getCell(j));
		return data;

	}
}
