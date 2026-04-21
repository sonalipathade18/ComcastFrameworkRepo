package com.comcast.crm.basetest;
import java.sql.SQLException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;

import databaseGenericUtility.comcast.crm.DatabaseGenericUtility;


public class BaseClass {
	
	//public  WebDriver driver=null;
	
	public DatabaseGenericUtility dbLib=new DatabaseGenericUtility();
	public FileUtility fLib=new FileUtility();
	public ExcelUtility eLib=new ExcelUtility();
	public WebDriverUtility wd=new WebDriverUtility();
	public JavaUtility ju=new JavaUtility();
	public  WebDriver driver;
	public static  WebDriver sdriver=null;

	public ExtentSparkReporter spark;
	public ExtentReports report;

	
	@BeforeSuite
	public void configBS() throws SQLException{
		
		System.out.println("===Connect to DB,report Config====");
		dbLib.getDbConnection();
		
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report.html");
		 spark.config().setDocumentTitle("CRM Test Suite Result");
		 spark.config().setReportName("CRM Report");
		 spark.config().setTheme(Theme.DARK);
		 
		 //Add enviroment information&create Test
		  report=new ExtentReports();
		 report.attachReporter(spark);
		 report.setSystemInfo("OS", "Windows-11");
		 report.setSystemInfo("BROWSER", "CHROME-100");
	}
	
	@BeforeClass
	public void configBC() throws Throwable {
		
		System.out.println("===Launch The BROWSER===");
		String BROWSER=fLib.getDataFromPropertyFile("browser");
		
		
		 
		// WebDriver driver=null;
		 if(BROWSER.equals("chrome")) {
			 driver=new ChromeDriver(); 
			 
		 }else if(BROWSER.equals("firefox")) {
			 driver=new FirefoxDriver();
				 
		 }else if(BROWSER.equals("edge")) {
			 driver=new EdgeDriver();
			 
		 }else {
			 driver=new ChromeDriver();
		 }
		 sdriver=driver;
		
	}
	
	@BeforeMethod
	public void configBM(ITestContext context) throws Throwable {
		
		System.out.println("==Login==");
		context.setAttribute("driver", driver);
		String URL=fLib.getDataFromPropertyFile("url");
		String USERNAME=fLib.getDataFromPropertyFile("username");
		String PASSWORD=fLib.getDataFromPropertyFile("password");
		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(URL,USERNAME, PASSWORD);
	}
	
	@AfterMethod
	public void configAM() {
		
		System.out.println("==LogOut==");
		HomePage hp=new HomePage(driver);
				hp.logout();
		
	}
	
	@AfterClass
	public void configAC() {
		
		System.out.println("==Close the Browser");
		driver.quit();
	}
	
	@AfterSuite
	public void configAS() throws Exception {
		
		System.out.println("===close DB,Report backUp");
		dbLib.closeDbconnection();
		report.flush();
	}
	

}
