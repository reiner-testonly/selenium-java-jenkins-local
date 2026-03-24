package me.reiner.tutorial.utils;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Allure;

public class ScreenshotUtility {
	
	private static ConfigReader config = ConfigReader.getInstance();

	public static String captureScreenshot(WebDriver driver, String filename) {
		// Convert web driver to TakesScreenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		// Call getScreenshotAs method to create image file
		File source = ts.getScreenshotAs(OutputType.FILE);
		String screenshotFilePath = saveScreenshot(source, filename);
		
		return screenshotFilePath;
	}
	
	public static void captureScreenshotAsByte(WebDriver driver) {
		byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
		Allure.addAttachment("Failure Screenshot", "image/png", new ByteArrayInputStream(screenshot), ".png");
	}
	
	public static String captureWebElementScreenshot(WebElement element, String filename) {
		File source = element.getScreenshotAs(OutputType.FILE);
		String screenshotFilePath = saveScreenshot(source, filename);
		
		return screenshotFilePath;
	}
	
	private static String saveScreenshot(File source, String filename) {
		try {
			// Create unique file name using test name and timestamp
			String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
	        String destinationPath = System.getProperty("user.dir") + config.get(PropFiles.CONFIG, "test.screenshot.dir") + filename + "_" + timestamp + ".png";
	        File destination = new File(destinationPath);
	
	        // Copy file to the new destination
	        FileUtils.copyFile(source, destination);
	        System.out.println("Screenshot captured: " + destinationPath);
	        
	        return destinationPath;
		}
		catch (IOException e) {
	        System.out.println("Exception while taking screenshot: " + e.getMessage());
	        return null;
	    }
	}
}
