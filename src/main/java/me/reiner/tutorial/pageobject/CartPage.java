package me.reiner.tutorial.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends BasePage {

	@FindBy(css = ".cart .items")
	private List<WebElement> cartItems;
	
	@FindBy(css = ".subtotal button")
	private WebElement btnCheckout;
	
	By productNameBy = By.tagName("h3");
	
	public CartPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	public List<WebElement> getProductsInCart() {
		return this.cartItems;
	}
	
	public void checkoutCart() {
		btnCheckout.click();
	}
	
	public boolean isProductInCart(String productName) {
		boolean isProductFound = getProductsInCart().stream()
				.anyMatch(p -> p.findElement(productNameBy).getText().equalsIgnoreCase(productName));
		return isProductFound;
	}
	
}
