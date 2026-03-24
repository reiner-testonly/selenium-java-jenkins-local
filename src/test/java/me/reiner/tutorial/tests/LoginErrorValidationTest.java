package me.reiner.tutorial.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import me.reiner.tutorial.BaseTest;
import me.reiner.tutorial.TestRetryAnalyzer;
import me.reiner.tutorial.pageobject.LoginPage;

public class LoginErrorValidationTest extends BaseTest {
	
	@Test(groups = {"ErrorHandling"}, retryAnalyzer = TestRetryAnalyzer.class)
	@Description("Verify user with invalid password will not be able to login")
	public void invalidPassword() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.goTo();
		loginPage.login("reiner.testonly@gmail.com", "Mitel12311123");
		Assert.assertEquals(loginPage.getToastMessage(), "Incorrect email or password.");
	}
	
	@Test(groups = {"ErrorHandling"}, retryAnalyzer = TestRetryAnalyzer.class)
	@Description("Verify user with invalid username will not be able to login")
	public void invalidUsername() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.goTo();
		loginPage.login("reiner.testonly1@gmail.com", "Mitel123");
		Assert.assertEquals(loginPage.getToastMessage(), "Incorrect email or password.");
	}
	
	@Test(dataProvider = "getData", groups = {"DataProvider"}, retryAnalyzer = TestRetryAnalyzer.class)
	@Description("Verify user with invalid email will not be able to login")
	public void invalidEmail(HashMap<String, String> input) {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.goTo();
		loginPage.login(input.get("email"), input.get("password"));
		Assert.assertEquals(loginPage.getToastMessage(), "Incorrect email or password.");
		Assert.fail("Intentional failure.");
	}
	
	@DataProvider
	private Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") + "/src/test/java/me/reiner/tutorial/data/Users.json");
		
		return new Object[][] {{data.get(0)}, {data.get(1)}};
	}

}
