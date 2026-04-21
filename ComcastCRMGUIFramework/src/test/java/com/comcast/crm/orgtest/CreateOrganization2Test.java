package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.objectrepositoryutility.LoginPage;

public class CreateOrganization2Test {
	
public static void main(String[] args) throws Exception {
		
		FileInputStream fis=new FileInputStream("./configAppData/commondata.properties");
		Properties pobj=new Properties();
		pobj.load(fis);
		
		String BROWSER=pobj.getProperty("browser");
		String URL=pobj.getProperty("url");
		String USERNAME=pobj.getProperty("username");
		String PASSWORD=pobj.getProperty("password");
		
		//generate the random Number
		
		Random random=new Random();
		int randomInt=random.nextInt(1000);
		
		//read testScript data from excel file
		
		FileInputStream fis1=new FileInputStream("./testdata/TestCaseForAutomated.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		 Sheet sh=wb.getSheet("Sheet1");
		 Row row=sh.getRow(1);
		 String orgName=row.getCell(1).toString()+randomInt;
		 wb.close();
		 
		 
		 //WebDriver driver=new ChromeDriver();
		 
		 WebDriver driver=null;
		 if(BROWSER.equals("chrome")) {
			 driver=new ChromeDriver(); 
			 
		 }else if(BROWSER.equals("firefox")) {
			 driver=new FirefoxDriver();
				 
		 }else if(BROWSER.equals("edge")) {
			 driver=new EdgeDriver();
			 
		 }else {
			 driver=new ChromeDriver();
		 }
		 //step1:login to app
		 
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		 driver.get(URL);
		 
		 LoginPage lp=PageFactory.initElements(driver, LoginPage.class);
		 
		 lp.getUsernameEdt().sendKeys("admin");
		 
		 lp.getPasswordEdt().sendKeys("admin");
		 
		 lp.getLoginBtn().click();
		 
		 
		 
		 
		 
		 //step 5:logout
		 
		 driver.quit();
		 
		 
		 

		
	}


}



