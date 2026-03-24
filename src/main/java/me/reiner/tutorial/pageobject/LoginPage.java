package me.reiner.tutorial.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import me.reiner.tutorial.utils.PropFiles;

public class LoginPage extends BasePage {
	
	private WebDriver driver;
	
	@FindBy(id = "userEmail")
	private WebElement inputUsername;

	@FindBy(id = "userPassword")
	private WebElement inputPassword;
	
	@FindBy(id = "login")
	private WebElement btnLogin;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void goTo() {
		this.driver.get(config.get(PropFiles.CONFIG, "base.url"));
	}
	
	public void login(String username, String password) {
		this.inputUsername.sendKeys(username);
		this.inputPassword.sendKeys(password);
		this.btnLogin.click();
	}
	
	

}
