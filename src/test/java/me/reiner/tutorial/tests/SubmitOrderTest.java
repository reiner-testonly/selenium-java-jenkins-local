package me.reiner.tutorial.tests;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import me.reiner.tutorial.BaseTest;
import me.reiner.tutorial.TestRetryAnalyzer;
import me.reiner.tutorial.pageobject.CartPage;
import me.reiner.tutorial.pageobject.LoginPage;
import me.reiner.tutorial.pageobject.MyOrdersPage;
import me.reiner.tutorial.pageobject.OrderConfirmationPage;
import me.reiner.tutorial.pageobject.OrderPaymentPage;
import me.reiner.tutorial.pageobject.ProductPage;

public class SubmitOrderTest extends BaseTest {

	@Test(retryAnalyzer = TestRetryAnalyzer.class)
	@Description("Verify user can successfully order")
	public void submitOrder() throws InterruptedException {

		// login
		LoginPage loginPage = new LoginPage(driver);
		loginPage.goTo();
		loginPage.login("reiner.testonly@gmail.com", "Mitel123");
		
		ProductPage productPage = new ProductPage(driver);
		String toastMessage = productPage.getToastMessage();
		Assert.assertEquals(toastMessage, "Login Successfully");
		
		productPage.waitForToastMessageToDisappear();
		
		// Find the items to purchase
		List<String> productsToPurchase = new ArrayList<String>(Arrays.asList("ZARA COAT 3", "iphone 13 pro"));
		
		for (String productName : productsToPurchase) {

			// Add products to purchase to cart
			boolean isProductDisplayed = productPage.isProductDisplayed(productName);
			if (isProductDisplayed) {
				productPage.addProductToCart(productName);
				productPage.waitForSpinnerToAppear();
				Assert.assertEquals(productPage.getToastMessage(), "Product Added To Cart");
				productPage.waitForToastMessageToDisappear();
				
			} else {
				Assert.fail("'" + productName + "' is not found in the item list!");
			}
		}

		// view cart items
		productPage.viewMyCart();
		
		CartPage cartPage = new CartPage(driver);
		List<WebElement> cartItems = cartPage.getProductsInCart();
		Assert.assertEquals(cartItems.size(), productsToPurchase.size());

		for (String productName : productsToPurchase) {
			Assert.assertTrue(cartPage.isProductInCart(productName), "Product '" + productName + "' is not found in cart.");
		}

		cartPage.scrollDown();
		cartPage.checkoutCart();
		
		OrderPaymentPage paymentPage = new OrderPaymentPage(driver);
		
		Assert.assertTrue(paymentPage.getPaymentInformation().isDisplayed());

		paymentPage.selectCountry("philippines");
		paymentPage.placeOrder();
		
		OrderConfirmationPage orderConfirmationPage = new OrderConfirmationPage(driver);
		
		String header = orderConfirmationPage.getHeaderText();
		Assert.assertEquals(header.toUpperCase().trim(), "THANKYOU FOR THE ORDER.");

		List<String> orderIds = orderConfirmationPage.getOrderIds();

		orderIds.forEach(System.out::println);
	}
	
	@Test(dependsOnMethods = {"submitOrder"}, retryAnalyzer = TestRetryAnalyzer.class)
	@Description("Verify user can view order history")
	public void orderHistory() throws InterruptedException {
		// login
		LoginPage loginPage = new LoginPage(driver);
		loginPage.goTo();
		loginPage.login("reiner.testonly@gmail.com", "Mitel123");
		
		ProductPage productPage = new ProductPage(driver);
		productPage.viewOrderHistory();
		
		MyOrdersPage ordersPage = new MyOrdersPage(driver);
		Assert.assertTrue(ordersPage.verifyOrderDisplayed("ZARA COAT 3"));
		Assert.assertTrue(ordersPage.verifyOrderDisplayed("iphone 13 pro"));
	}

}
