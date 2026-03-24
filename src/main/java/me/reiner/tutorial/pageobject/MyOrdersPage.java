package me.reiner.tutorial.pageobject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyOrdersPage extends BasePage {
	
	@FindBy(css = "tr > td:nth-child(3)")
	private List<WebElement> productNames;
	
	public MyOrdersPage(WebDriver driver) {
		super(driver);
		
		PageFactory.initElements(driver, this);
	}
	
	public boolean verifyOrderDisplayed(String productName) {
		return productNames.stream().anyMatch(p -> p.getText().equalsIgnoreCase(productName));
	}

}
