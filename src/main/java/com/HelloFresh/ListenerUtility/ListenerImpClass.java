package com.HelloFresh.ListenerUtility;

import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.HelloFresh.BaseClassUtility.BaseClassUtility;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenerImpClass implements ISuiteListener ,  ITestListener {
	
	public ExtentSparkReporter spark;
	public ExtentReports report;
	public static ExtentTest test ;
	
	
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("========"+result.getMethod().getMethodName()+"========START=======");
		 test = report.createTest(result.getMethod().getMethodName());
		 test.log(Status.INFO,result.getMethod().getMethodName()+"=======STARTED======");
	}
		
	

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS,result.getMethod().getMethodName()+"========COMPLETED==========");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
String testName = result.getMethod().getMethodName();
		
		String time=new Date().toString().replace(" ", " ").replace(":", "_");
		TakesScreenshot tks=(TakesScreenshot)BaseClassUtility.sdriver;
		String filepath = tks.getScreenshotAs(OutputType.BASE64);
		
		test.addScreenCaptureFromBase64String(filepath,testName+" "+time);
	     test.log(Status.FAIL,result.getMethod().getMethodName()+"==========FAILED========");
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
		
	}

	@Override
	public void onStart(ITestContext context) {
		
		
	}

	@Override
	public void onFinish(ITestContext context) {
	
		
	}

	@Override
	public void onStart(ISuite suite) {
		System.out.println("Report Configuration");
		
//		Spark Report Config

		  String time=new Date().toString().replace(" ", "").replace(":", "");
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report"+time+".html");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		
//		add Env Indormation & create test
		 report= new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("BROWSER", "Chrome-100");
		}
		
	

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("Report Backup");
		report.flush();
		
	}

}
