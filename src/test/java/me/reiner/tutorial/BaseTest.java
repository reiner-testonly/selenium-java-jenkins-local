package me.reiner.tutorial;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import me.reiner.tutorial.utils.ConfigReader;
import me.reiner.tutorial.utils.PropFiles;

public class BaseTest {
	
	protected WebDriver driver;
	protected ConfigReader config = ConfigReader.getInstance();
	
	public WebDriver getDriver() {
		return this.driver;
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
		// read json to string
		String jsonContent = FileUtils.readFileToString(
					new File(filePath), 
					StandardCharsets.UTF_8);
		
		// string to json databind
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
				});
		
		return data;
		
	}

	@BeforeMethod(alwaysRun=true)
	public void initializeDriver() throws IOException {
		
		String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : config.get(PropFiles.CONFIG, "browser");
		
		switch(browserName.toUpperCase()) {
			case "FIREFOX":
				driver = new FirefoxDriver(); 
				break;
			case "EDGE":
				driver = new EdgeDriver();
				break;
			case "CHROME-HEADLESS":
				ChromeOptions options = new ChromeOptions();
				options.addArguments("headless");
				
				driver = new ChromeDriver(options);
				driver.manage().window().setSize(new Dimension(1440, 900));
				break;	
			case "CHROME":
			default:
				driver = new ChromeDriver();
				break;	
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@AfterMethod(alwaysRun=true)
	public void cleanUp() {
		driver.quit();
	}
}
