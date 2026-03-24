package me.reiner.tutorial.pageobject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import me.reiner.tutorial.utils.ConfigReader;

public abstract class BasePage {
	
	private WebDriver driver;
	protected ConfigReader config = ConfigReader.getInstance();
	
	@FindBy(id = "toast-container")
	private WebElement toastMessage;
	
	@FindBy(tagName = "ngx-spinner")
	private WebElement spinner;
	
	@FindBy(css = "button[routerlink$='cart']")
	private WebElement cart;
	
	@FindBy(css = "button[routerlink$='myorders']")
	private WebElement orders;
	
	protected BasePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public String getToastMessage() {
		WebElement element = this.waitForElementToAppear(toastMessage);
		return element.getText();
	}
	
	public void waitForToastMessageToAppear() {
		this.waitForElementToAppear(toastMessage);
	}
	
	public void waitForToastMessageToDisappear() {
		this.waitForElementToDisappear(toastMessage);
	}
	
	public void waitForSpinnerToAppear() {
		this.waitForElementToAppear(spinner);
	}
	
	public void waitForSpinnerToDisappear() {
		this.waitForElementToDisappear(spinner);
	}
	
	protected WebElement waitForElementToAppear(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	protected WebElement waitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	protected Boolean waitForElementToDisappear(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.invisibilityOf(element));
	}
	
	protected List<WebElement> findChildElements(WebElement parentElement, By findBy) {
		return parentElement.findElements(findBy);
	}
	
	protected WebElement findChildElement(WebElement parentElement, By findBy) {
		return parentElement.findElement(findBy);
	}
	
	public void scrollDown() throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 1000)");
		Thread.sleep(1000);
	}
	
	public void viewMyCart() {
		this.cart.click();
	}
	
	public void viewOrderHistory() {
		this.orders.click();
	}

}
