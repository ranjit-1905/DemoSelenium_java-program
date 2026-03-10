package com.utility;

import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
//	
//	syntax ---> Flie file = new File("excelfilepath")
//	       ---> Workbook book =new Xssfworbook(file)
//	@throws IOExpection
//	@throws invalidFormatExcpection
//	
//	public static void getparticularcellData() {
//		try {
//			File file = new File(
//					"C:\\Users\\ranjith.raghavan\\OneDrive - HTC Global Services, Inc\\Documents\\DataDriven_IPT.xlsx");
//			Workbook book = new XSSFWorkbook(file);
//			Sheet sheet = book.getSheet("Sheet1");
//			Row row = sheet.getRow(0);
//			Cell cell = row.getCell(0);
//			String data = cell.getStringCellValue();
//			System.out.println(data);
//
//		} catch (Exception e) {
//
//			e.printStackTrace();
//		}
//
//	}

	public static void getAllData() {
		try {
			File file = new File(
				"C:\\Users\\ranjith.raghavan\\OneDrive - HTC Global Services, Inc\\Documents\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("Sheet1");
			int lastRowNum = sheet.getLastRowNum();
			System.out.println("No Of Row " + lastRowNum);

			short lastCellNum = sheet.getRow(0).getLastCellNum();

			System.out.println("No Of Row " + lastCellNum);

			for (int i = 1; i < lastRowNum; i++) {

				Row row = sheet.getRow(i);

				for (int j = 0; j < lastCellNum; j++) {

					Cell cell = row.getCell(j);
					//Format --> DataFormatter-->String
					DataFormatter dataformat=new DataFormatter();
					String data = dataformat.formatCellValue(cell);
					//String data = cell.getStringCellValue();
					System.out.println(data);
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

	}
	
	public static String  getparticularcellDataAfter(int rowValue ,int cloumnValue) {
		
		String data = null;
		
		try {
			File file = new File(
					"C:\\Users\\ranjith.raghavan\\OneDrive - HTC Global Services, Inc\\Documents\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("Sheet1");
			Row row = sheet.getRow(rowValue);
			Cell cell = row.getCell(cloumnValue);
			
			DataFormatter dataformat=new DataFormatter();
		    data = dataformat.formatCellValue(cell);
			
			

		} catch (Exception e) {

		}
		
		return data;

	}


	
}
