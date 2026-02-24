package com.neotech.utils;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	public static Object[][] excelIntoArray(String filePath, String sheetName) {
		try {

			// open a channel to the excel file
			FileInputStream fis = new FileInputStream(filePath);
			Workbook book = new XSSFWorkbook(fis);

			Sheet sheet = book.getSheet(sheetName);

			int rowNumber = sheet.getPhysicalNumberOfRows();
			int colNumber = sheet.getRow(0).getLastCellNum();

			Object[][] data = new Object[rowNumber -1][colNumber];

			for (int row = 1; row < rowNumber; row++) {
				for (int col = 0; col < colNumber; col++) {
					String cellData = sheet.getRow(row).getCell(col).toString();
					data[row - 1][col] = cellData;
				}
			}
			
			book.close();
			return data;

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	
	public static List<Map<String, String>> excelIntoListOfMaps(String filePath, String sheetName) {
		try {

			// open a channel to the excel file
			FileInputStream fis = new FileInputStream(filePath);
			Workbook book = new XSSFWorkbook(fis);

			Sheet sheet = book.getSheet(sheetName);

			int rowNumber = sheet.getPhysicalNumberOfRows();
			int colNumber = sheet.getRow(0).getLastCellNum();

			List<Map<String, String>> data = new ArrayList<>();

			for (int row = 1; row < rowNumber; row++) {
				Map<String, String> rowMap = new LinkedHashMap<>();
				for (int col = 0; col < colNumber; col++) {

					String key = sheet.getRow(row).getCell(col).toString();
					String value = sheet.getRow(row).getCell(col).toString();

					rowMap.put(key, value);
				}

				data.add(rowMap);
			}

			book.close();
			return data;

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
