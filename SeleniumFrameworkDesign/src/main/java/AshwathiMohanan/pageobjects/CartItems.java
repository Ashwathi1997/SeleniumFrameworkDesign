package AshwathiMohanan.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import AshwathiMohanan.AbstractComponents.AbstractComponent;

public class CartItems{
	
	WebDriver driver;
	public CartItems(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(css=".totalRow button")
	WebElement checkOut;
	
	
	
	public boolean goToCart(String productName)
	{
		Boolean match = cartProducts.stream()
				.anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		return match;
		
	}
	
	public PaymentPage goToCheckout()
	{
		checkOut.click();
		PaymentPage paymentPage = new PaymentPage(driver);
		return paymentPage;
	}
	
	
}
