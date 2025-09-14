package com.utility;

import java.io.File;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReadData {
	static FileReaderManager fileReader;
	
	public static void readParticularCell() throws Throwable{
		
		
			File file = new File(fileReader.getDataProperty("FilePath"));
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("Sheet1");
			Row row = sheet.getRow(3);
			Cell cell = row.getCell(0);
			DataFormatter dataformat = new DataFormatter();
			String cellValue = dataformat.formatCellValue(cell);
			System.out.println("Particular Cell Value : " + cellValue);	
	}
public static void readParticularRow() throws Throwable {
	
	File file = new File (fileReader.getDataProperty("FilePath"));
	Workbook book1 = new XSSFWorkbook(file);
	Row row = book1.getSheet("Sheet1").getRow(4);
	System.out.println("To Print Particular row ");
	for (int i = 0; i < row.getLastCellNum(); i++) {
	Cell cell = row.getCell(i);	
	DataFormatter dataformat = new DataFormatter();
	String cellValue = dataformat.formatCellValue(cell);
	System.out.print(cellValue + "  ");
	}

			
}
public static void readEntireData() throws Throwable, IOException {

	File file = new File (fileReader.getDataProperty("FilePath"));
	Workbook book = new XSSFWorkbook(file);
	int lastRow = book.getSheet("Sheet1").getLastRowNum();
	System.out.println("To Print Entire Sheet ");
	for (int i = 0; i <=lastRow; i++) {
		Row row = book.getSheet("Sheet1").getRow(i);
		short lastCellNum = row.getLastCellNum();
	for (int j = 0; j <=lastCellNum; j++) {
		Cell cell = row.getCell(j);
	DataFormatter dataformat = new DataFormatter();
	String cellValue = dataformat.formatCellValue(cell);
	System.out.print(cellValue + "  ");
	}
	System.out.println("");
	}	
}

public static String readParticularData(int rowValue, int cellValue) throws Throwable {
	File file = new File(fileReader.getDataProperty("FilePath"));
	Workbook book = new XSSFWorkbook(file);
	Sheet sheet = book.getSheet("Sheet1");
	Cell cell = sheet.getRow(rowValue).getCell(cellValue);
	DataFormatter dataFormat = new DataFormatter();
	String formatCellValue = dataFormat.formatCellValue(cell);
	System.out.println(formatCellValue);
	return formatCellValue;
	
}
	
	public static void main(String[] args) throws Throwable {
		//readParticularCell();
		//readParticularRow();
		readEntireData();
		//readParticularData(1, 1);
	}
}















