package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String getDataFromExcel(String sheetName,int rowNum,int celNum) throws Exception {
		
		FileInputStream fis=new FileInputStream("./testdata/TestCaseAutomated.xlsx");
		
		Workbook wb=WorkbookFactory.create(fis);
		
	String data=wb.getSheet(sheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
			wb.close();
		return"data";
		
			
	}
	public int getRowcount(String sheetName) throws Exception {
		
FileInputStream fis=new FileInputStream("./testdata/TestCaseAutomated.xlsx");
		
		Workbook wb=WorkbookFactory.create(fis);
		
		int rowCount=wb.getSheet(sheetName).getLastRowNum();
		
		return rowCount;
		
	}
	
	public void setDataIntoExcel(String sheetName,int rowNum,int celNum,String data) throws Exception {
FileInputStream fis=new FileInputStream("./testdata/TestCaseAutomated.xlsx");
		
		Workbook wb=WorkbookFactory.create(fis);
		wb.getSheet(sheetName).getRow(rowNum).createCell(celNum);
		
		
		FileOutputStream fos=new FileOutputStream("./testdata/TestCaseAutomated.xlsx");
		
		wb.write(fos);
		wb.close();
		
		
		
		
	}
	
	
	

}
