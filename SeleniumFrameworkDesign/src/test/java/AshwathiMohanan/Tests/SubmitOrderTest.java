package AshwathiMohanan.Tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import AshwathiMohanan.TestComponents.BaseTest;
import AshwathiMohanan.pageobjects.CartItems;
import AshwathiMohanan.pageobjects.LandingPage;
import AshwathiMohanan.pageobjects.OrderDetails;
import AshwathiMohanan.pageobjects.OrderPage;
import AshwathiMohanan.pageobjects.PaymentPage;
import AshwathiMohanan.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";
	
	@Test(dataProvider = "getData", groups= {"Purchases"})
	public void submitOrder(HashMap<String, String> input) throws IOException {
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartItems cartItems = productCatalogue.goToCartPage();

		Boolean match = cartItems.goToCart(input.get("product"));
		Assert.assertTrue(match);
		PaymentPage paymentPage = cartItems.goToCheckout();
		paymentPage.enterPaymentDetails("India");

		OrderDetails orderDetails = paymentPage.SubmitPaymentDetails();
		String confirmMessage = orderDetails.getConfirmationDetails();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
	@Test(dependsOnMethods={"submitOrder"})
	public void OrderHistoryTest()
	{
		//Verify the order 
		ProductCatalogue productCatalogue = landingPage.loginApplication("ashwathi.mohanan7@gmail.com", "Ashwathi@123");
		OrderPage orderPage = productCatalogue.orderPage();
		Boolean match = orderPage.VerifyOrderDisplay(productName);
		Assert.assertTrue(match);
		
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")
				+"//src//test//java//AshwathiMohanan//data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
		
		
	}
	
	//@DataProvider
	//public Object[][] getData()
	//{
	//	return new Object[][] {{"anshika@gmail.com","Iamking@000","ZARA COAT 3"},{"ashwathi.mohanan7@gmail.com","Ashwathi@123","ADIDAS ORIGINAL"}};
	//}
	
	//HashMap<String, String> map = new HashMap<String, String>();
	//map.put("email", "anshika@gmail.com");
	//map.put("password", "Iamking@000");
	//map.put("product", "ZARA COAT 3");
			
	//HashMap<String, String> map1 = new HashMap<String, String>();
	//map1.put("email", "ashwathi.mohanan7@gmail.com");
	//map1.put("password", "Ashwathi@123");
	//map1.put("product", "ADIDAS ORIGINAL");
			
	
	
	
	
	
	
	
	
}
