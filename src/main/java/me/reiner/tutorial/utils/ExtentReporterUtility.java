package me.reiner.tutorial.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterUtility {
	
	private static ConfigReader config = ConfigReader.getInstance();
	
	public static String getReportPath() {
		config.get(PropFiles.CONFIG, "browser");
		String reportPath = System.getProperty("user.dir") + config.get(PropFiles.CONFIG, "test.report.filepath");
		return reportPath;
	}
	
	public static ExtentReports getReporterObject() {
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(getReportPath());
		sparkReporter.config().setDocumentTitle("Automation Test Result");
		sparkReporter.config().setReportName("Web Automation Results");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Tester", "Reiner Tolentino");
		
		return extent;
		
	}
	

}
