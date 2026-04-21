package com.comcast.crm.listnerutility;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.basetest.BaseClass;


public class ListImpClass implements ITestListener,ISuiteListener {

	public ExtentSparkReporter spark;
	public static ExtentReports report;	
	 ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		// TODO Auto-generated method stub
		System.out.println("Report configuration");
		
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

	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		System.out.println("Report backUp");
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		
	  System.out.println("==========="+result.getMethod().getMethodName()+"=====START=====");
	  
	  
		 ExtentTest test= report.createTest(result.getMethod().getMethodName());

		 
	  
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		  System.out.println("=========="+result.getMethod().getMethodName()+"======END========");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		String testName=result.getMethod().getMethodName();
		
TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
		
		String filepath=	ts.getScreenshotAs(OutputType.BASE64);
		String time=new Date(1).toString().replace(" ", " ").replace(" :", "_");
		
		test.addScreenCaptureFromBase64String(filepath,testName+"_"+time);

		
	
	}

	/*
	 * @Override public void onTestSkipped(ITestResult result) { // TODO
	 * Auto-generated method stub ITestListener.super.onTestSkipped(result); }
	 * 
	 * @Override public void onTestFailedButWithinSuccessPercentage(ITestResult
	 * result) { // TODO Auto-generated method stub
	 * ITestListener.super.onTestFailedButWithinSuccessPercentage(result); }
	 * 
	 * @Override public void onTestFailedWithTimeout(ITestResult result) { // TODO
	 * Auto-generated method stub
	 * ITestListener.super.onTestFailedWithTimeout(result); }
	 */

	/*
	 * @Override public void onStart(ITestContext context) { // TODO Auto-generated
	 * method stub ITestListener.super.onStart(context); }
	 */


	
}	


