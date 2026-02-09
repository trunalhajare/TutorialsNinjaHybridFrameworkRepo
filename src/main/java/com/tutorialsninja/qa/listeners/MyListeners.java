package com.tutorialsninja.qa.listeners;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tutorialsninja.qa.utils.ExtentReporters;

public class MyListeners implements ITestListener{
	
	ExtentReports extentReport;
	ExtentTest extentTest;
	
	@Override
	public void onStart(ITestContext context) {
	
		try {
			 extentReport=ExtentReporters.generateExtentReport();   //return the obj of ExtentReports
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestStart(ITestResult result) {
		
		String testName= result.getName();
	    extentTest =   extentReport.createTest(testName);
	    extentTest.log(Status.INFO,testName+" started Executing");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		String testName= result.getName();
		extentTest.log(Status.PASS,testName+" got succesfully executed");
		
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		String testname= result.getName();
		
		WebDriver driver=(WebDriver)result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
		
	    File srcScreenshot=	((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {

		String testname= result.getName();
		extentTest.log(Status.INFO, result.getThrowable());
		extentTest.log(Status.SKIP, testname + "got skipped");
	}
	
	@Override
	public void onFinish(ITestContext context) {
		extentReport.flush();
	}
	
}
