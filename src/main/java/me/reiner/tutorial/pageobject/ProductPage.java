package me.reiner.tutorial.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage extends BasePage {
	
	private By productsBy = By.className("card");
	private By productNameBy = By.tagName("b");
	
	@FindBy(className = "card")
	private List<WebElement> products;
	
	@FindBy(css = "button:last-of-type")
	private WebElement btnAddToCart;
	
	
	public ProductPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	public List<WebElement> getProductList() {
		this.waitForElementToAppear(productsBy);
		return this.products;
	}
	
	private WebElement getProductDisplayed(String productName) {
		WebElement product = getProductList().stream()
				.filter(p -> p.findElement(productNameBy).getText().equalsIgnoreCase(productName)).findFirst()
				.orElse(null);
		return product;
	}
	
	public boolean isProductDisplayed(String productName) {
//		WebElement product = getProductDisplayed(productName);
//		
//		if (product != null) {
//			return product.isDisplayed();
//		}
//		else {
//			return false;
//		}
		
		return getProductList().stream()
					.anyMatch(p -> p.findElement(productNameBy).getText().equalsIgnoreCase(productName));
	}
	
	public void addProductToCart(String productName) {
		WebElement product = getProductDisplayed(productName);
		this.findChildElement(product, By.cssSelector("button:last-of-type")).click();
	}

}
