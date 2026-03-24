package me.reiner.tutorial.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderPaymentPage extends BasePage {
	
	@FindBy(className = "payment")
	private WebElement paymentInformation;
	
	@FindBy(css = "[placeholder='Select Country']")
	private WebElement selCountry;
	
	@FindBy(css = ".actions .action__submit")
	private WebElement btnPlaceOrder;
	
	By countryDropdownItem = By.cssSelector(".ta-item");
	
	public OrderPaymentPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getPaymentInformation() {
		return paymentInformation;
	}
	
	public void selectCountry(String country) {
		selCountry.sendKeys(country);
		WebElement searchedCountry = this.waitForElementToAppear(countryDropdownItem);
		searchedCountry.click();
	}
	
	public void placeOrder() {
		btnPlaceOrder.click();
	}

}
