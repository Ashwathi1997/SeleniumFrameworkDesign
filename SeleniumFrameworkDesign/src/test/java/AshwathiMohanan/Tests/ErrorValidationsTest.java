package AshwathiMohanan.Tests;

import java.io.IOException;
import org.testng.IRetryAnalyzer;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import AshwathiMohanan.TestComponents.BaseTest;
import AshwathiMohanan.pageobjects.CartItems;
import AshwathiMohanan.pageobjects.ProductCatalogue;
import AshwathiMohanan.TestComponents.Retry;


public class ErrorValidationsTest extends BaseTest{

	@Test(groups= {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException {
		String productName = "ZARA COAT 3";
		landingPage.loginApplication("ashwathi7@gmail.com", "Ashwathi@0123");
		Assert.assertEquals("Incorrect email password",landingPage.getErrorMessage());
		}
	@Test
	public void ProductErrorValidation() throws IOException {
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("ashwathi.mohanan7@gmail.com", "Ashwathi@123");

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartItems cartItems = productCatalogue.goToCartPage();

		Boolean match = cartItems.goToCart("ZARA COAT 33");
		Assert.assertFalse(match);
		}
}
