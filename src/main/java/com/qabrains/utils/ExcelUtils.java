package com.qabrains.utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {
	
	private Workbook workbook;
	private Sheet sheet;
	private String filePath;
	
	//=================================================
    // Constructor
    //=================================================

	public ExcelUtils(String path) throws Exception {

	    this.filePath = path;

	    FileInputStream fis = new FileInputStream(path);

	    workbook = WorkbookFactory.create(fis);

	    sheet = workbook.getSheetAt(0);

	    fis.close();
	}
	
	public ExcelUtils(String path, String sheetName) throws Exception {

	    this.filePath = path;

	    FileInputStream fis = new FileInputStream(path);

	    workbook = WorkbookFactory.create(fis);

	    sheet = workbook.getSheet(sheetName);

	    fis.close();
	}
	
	//=================================================
    // Read Methods
    //=================================================

	public String getData(int row, int col) {

	    Row excelRow = sheet.getRow(row);

	    if (excelRow == null) {
	        return "";
	    }

	    Cell cell = excelRow.getCell(col);

	    if (cell == null) {
	        return "";
	    }

	    DataFormatter formatter = new DataFormatter();

	    return formatter.formatCellValue(cell).trim();
	}
    
    public int getRowCount() {

        return sheet.getLastRowNum();
    }
    
    public int getColumnCount() {

        return sheet.getRow(0).getLastCellNum();
    }
    
    public Object[][] getExcelData() {

        int rows = getRowCount();

        Object[][] data = new Object[rows][4];

        for (int i = 1; i <= rows; i++) {

            // Excel Row Number
            data[i - 1][0] = i;

            // Email
            data[i - 1][1] = getData(i, 0);

            // Password
            data[i - 1][2] = getData(i, 1);

            // Expected Result
            data[i - 1][3] = getData(i, 2);
        }

        return data;
    }
    
    //=================================================
    // Write Methods
    //=================================================
    
    public void writeData(int row, int col, String value) {

        Row excelRow = sheet.getRow(row);

        if (excelRow == null) {

            excelRow = sheet.createRow(row);
        }

        if (excelRow.getCell(col) == null) {

            excelRow.createCell(col);
        }

        excelRow.getCell(col).setCellValue(value);
    }
    
    public void saveWorkbook() throws IOException {

        FileOutputStream fos = new FileOutputStream(filePath);

        workbook.write(fos);

        fos.close();
    }
    
  //=================================================
 // Checkout Data
 //=================================================

 public Object[][] getCheckoutData() {

     int rows = getRowCount();

     Object[][] data = new Object[rows][8];

     for (int i = 1; i <= rows; i++) {

         // Excel Row Number
         data[i - 1][0] = i;

         // Email
         data[i - 1][1] = getData(i, 1);

         // Password
         data[i - 1][2] = getData(i, 2);

         // First Name
         data[i - 1][3] = getData(i, 3);

         // Last Name
         data[i - 1][4] = getData(i, 4);

         // Zip Code
         data[i - 1][5] = getData(i, 5);

         // Expected Result
         data[i - 1][6] = getData(i, 6);

         // Test Type
         data[i - 1][7] = getData(i, 9);
     }

     return data;
 }
    
    //=================================================
    // Close
    //=================================================
    
    public void closeWorkbook() throws IOException {

        if (workbook != null) {
            workbook.close();
        }
    }

}
