package me.reiner.tutorial;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.qameta.allure.Allure;
import me.reiner.tutorial.utils.ExtentReporterUtility;
import me.reiner.tutorial.utils.ScreenshotUtility;

public class TestListener implements ITestListener {
	
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	
	ExtentReports extent;
	ExtentTest test;
	
	@Override
	public void onStart(ITestContext context) {
		extent = ExtentReporterUtility.getReporterObject();
	}

	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		extentTest.get().skip(result.getThrowable());
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		saveScreenshot(result);
		extentTest.get().fail(result.getThrowable());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		saveScreenshot(result);
		extentTest.get().fail(result.getThrowable());
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		saveScreenshot(result);
		extentTest.get().fail(result.getThrowable());
	}
	
	private void saveScreenshot(ITestResult result) {
		
		Object currentClass = result.getInstance();
		
		if (currentClass instanceof BaseTest) {
			WebDriver driver = ((BaseTest) currentClass).getDriver();
			String screenshotFilePath = ScreenshotUtility.captureScreenshot(driver, result.getName());
			extentTest.get().addScreenCaptureFromPath(screenshotFilePath, result.getMethod().getMethodName());
			
			// Allure
			ScreenshotUtility.captureScreenshotAsByte(driver);
		}
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
	
}
