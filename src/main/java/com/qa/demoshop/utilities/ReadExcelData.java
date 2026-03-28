package com.qa.demoshop.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.qa.demoshop.exceptions.FrameworkExceptions;

public class ReadExcelData {
	static FileInputStream fis;
	static XSSFWorkbook book;
	static XSSFSheet sheet;
	static XSSFRow row;
	static XSSFCell cell;

	public static String getData(String excelPath, String sheetName, int rowNo, int cellNo) {
		try {
			fis = new FileInputStream(excelPath);
		} catch (FileNotFoundException e) {
			throw new FrameworkExceptions("===Invalid File path specified===");
		}
		try {
			book = new XSSFWorkbook(excelPath);
		} catch (IOException e) {
			throw new FrameworkExceptions("===Invalid File path specified===");
		}
		sheet = book.getSheet(sheetName);
		row = sheet.getRow(rowNo);
		cell = row.getCell(cellNo);
		return cell.getStringCellValue();
	}

	public static int getLastRow(String excelpath, String SheetName) throws IOException {
		fis = new FileInputStream(excelpath);
		book = new XSSFWorkbook(fis);
		return book.getSheet(SheetName).getLastRowNum();
	}

	public static int getLastCell(String excelpath, String sheetname) throws IOException {
		fis = new FileInputStream(excelpath);
		book = new XSSFWorkbook(fis);
		return book.getSheet(sheetname).getRow(0).getLastCellNum();
	}

	public static void closeExcel() throws IOException {
		book.close();
		fis.close();
	}

}
