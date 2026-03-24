package me.reiner.tutorial.pageobject;

import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderConfirmationPage extends BasePage {
	
	@FindBy(tagName = "h1")
	private WebElement lblHeader;
	
	@FindBy(className = "box")
	private WebElement thankYouBox;
	
	
	public OrderConfirmationPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	public String getHeaderText() {
		return lblHeader.getText();
	}
	
	public List<String> getOrderIds() {
		
		this.waitForElementToAppear(thankYouBox);
		
		List<WebElement> webElOrderIds = this.findChildElements(thankYouBox, By.xpath("//label[contains(text(), '|')]"));
		
		Pattern pattern = Pattern.compile("\\|\\s*(\\S+)\\s*\\|");
		List<String> orderIds = webElOrderIds.stream().map(WebElement::getText)
			.map(text -> {
				Matcher matcher = pattern.matcher(text);
				return matcher.find() ? matcher.group(1) : null;
			})
			.filter(Objects::nonNull)
			.collect(Collectors.toList());
		
		return orderIds;
	}

}
