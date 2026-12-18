package com.softwaretesting.generic;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/** Reads test data from the properties file and the Excel file. */
public class FileUtility {

	private static final String PROPERTIES_PATH = "./src/test/resources/config.properties";
	private static final String EXCEL_PATH = "./src/test/resources/TestData.xlsx";

	public String getPropertyData(String key) throws IOException {
		try (FileInputStream fis = new FileInputStream(PROPERTIES_PATH)) {
			Properties properties = new Properties();
			properties.load(fis);
			String value = properties.getProperty(key);
			if (value == null) {
				throw new IllegalArgumentException("'" + key + "' is missing in " + PROPERTIES_PATH);
			}
			return value;
		}
	}

	/** Row and cell indexes start from 0. */
	public String getExcelData(String sheetName, int rowIndex, int cellIndex) throws IOException {
		try (FileInputStream fis = new FileInputStream(EXCEL_PATH); Workbook workbook = WorkbookFactory.create(fis)) {
			return workbook.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).getStringCellValue();
		}
	}

}
