package AshwathiMohanan.Tests;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import static org.openqa.selenium.support.locators.RelativeLocator.with; // remember this

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Actions a=new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("ashwathi.mohanan7@gmail.com");	//Entered Username
		driver.findElement(By.cssSelector("input[formcontrolname='userPassword']")).sendKeys("Ashwathi@123");	//Entered Password	
		driver.findElement(By.cssSelector(".btn.btn-block.login-btn")).click();	//Clicked on Login
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div/a/div/p")));
		Assert.assertEquals(driver.findElement(By.xpath("//div/a/div/p")).getText(), "Automation Practice");
		List<WebElement> products = driver.findElements(By.xpath("//section/div/div/div/div/div"));	//WebElements collected
		//String productName1 =driver.findElement(By.xpath("//b[text()='ADIDAS ORIGINAL']")).getText();
		//System.out.println(productName1);
		for(int p=0;p<products.size();p++)
		{
			//System.out.println(products.get(p).getText());
			//if(products.get(p).getText().contains(productName1))
			//{	
				//Thread.sleep(2000);
				products.get(p).findElement(By.cssSelector(".btn.w-10.rounded")).click();	//Click Add to Cart
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
				wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
				
				//break;
			//}
		}
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']")))).click();	//View Cart
		String productName2  = driver.findElement(By.xpath("//div/div/h3")).getText(); //Get the added products text
		//Assert.assertEquals(productName2, productName1);	//Verify texts
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div/ul/li/button[@class='btn btn-primary']")).click(); //Checkout clicked	
		
		js.executeScript("window.scrollBy(0,0)");
		driver.findElement(By.cssSelector(".input.txt.text-validated")).clear();
		driver.findElement(By.cssSelector(".input.txt.text-validated")).sendKeys("1234567890098765");
		WebElement element1 = driver.findElement(By.xpath("//div/div/select[1]"));
		Select s1 = new Select(element1); 
		s1.selectByVisibleText("10");
		WebElement element2 = driver.findElement(By.xpath("//div/div/select[2]"));
		Select s2 = new Select(element2); 
		s2.selectByVisibleText("25");
		WebElement element3 = driver.findElement(By.xpath("//div[contains(text(),'CVV Code')]"));
		driver.findElement(with(By.tagName("input")).below(element3)).sendKeys("334");
		driver.findElement(By.xpath("(//input[@type='text'])[3]")).sendKeys("Ashwathi");
		driver.findElement(By.xpath("//div[@class='user__name mt-5']/input")).clear();
		driver.findElement(By.xpath("//div[@class='user__name mt-5']/input")).sendKeys("ashwathi@supermoney.in");
		driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("Ind");
		driver.findElement(By.xpath("(//section/button/span)[2]")).click();
		driver.findElement(By.cssSelector("a[class='btnn action__submit ng-star-inserted']")).click();	//Place the order clicked
		
		String actualElement1 = driver.findElement(By.cssSelector("[class='hero-primary']")).getText();
		String verify1 = " Thankyou for the order.";
		String expectedElement1 = verify1.toUpperCase().trim();
		Assert.assertEquals(actualElement1,expectedElement1);
		
		//String orderId1 = driver.findElement(By.xpath("(//label[@class='ng-star-inserted'])[1]")).getText().split(" "))[1];
		List<WebElement> orders = driver.findElements(By.xpath("//label[@class='ng-star-inserted']"));
		ArrayList<String> orderId= new ArrayList<String>();
		String temp;
		for(int i=0;i<orders.size();i++)
		{	
			System.out.println(orders.get(i).getText());
			temp=orders.get(i).getText().split(" ")[1];
			orderId.add(temp);	//Take the orderIds for verification
		}
		
		driver.findElement(By.cssSelector("[routerlink='/dashboard/myorders']")).click();
		List<WebElement> tableOrderIds = driver.findElements(By.xpath("//tbody/tr/th"));
		String capturedOrderId;
		int count=0;
		for(int i = 0;i<tableOrderIds.size();i++)
		{
			for(int j=0;j<orderId.size();j++)
			{
				capturedOrderId = tableOrderIds.get(i).getText();
				if(orderId.get(j).contains(capturedOrderId))
				{
					System.out.println("Summary Order ID: "+orderId.get(j)+" and Table Order ID: "+capturedOrderId+" matched as expected");//verify orderIds from table and summary
					count++;
				}
				if(count>=3) 
				{
					break;
				}
				
			}
			
		}
		
		driver.findElement(By.xpath("(//button[@class='btn btn-danger'])[5]")).click();	//Delete one Item
		String actualElement2 = driver.findElement(By.xpath("//div[@role='alert']")).getText();
		Assert.assertEquals(actualElement2, "Orders Deleted Successfully");	//Verify the same
		
		
		String expectedElement3 = driver.findElement(By.xpath("(//tbody/tr/th)[1]")).getText();	//View first order
		System.out.println(expectedElement3);
		driver.findElement(By.xpath("(//button[@class='btn btn-primary'])[1]")).click();
		String actualElement3 = driver.findElement(By.cssSelector("div[class='col-text -main']")).getText();
		System.out.println(actualElement3);
		Assert.assertEquals(actualElement3, expectedElement3);	//Verify the orderId
		
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".btn.-teal")));
		driver.findElement(By.cssSelector(".btn.-teal")).click(); //Go back to orders
		
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Go Back to Cart')]")));
		driver.findElement(By.xpath("//button[contains(text(),'Go Back to Cart')]")).click();//Go back to cart
		
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Continue Shopping')]")));
		driver.findElement(By.xpath("//button[contains(text(),'Continue Shopping')]")).click();	//Continue Shopping
		Assert.assertEquals(driver.findElement(By.xpath("//div/a/div/p")).getText(), "Automation Practice");
		
		System.out.println("Text Execution Completed");
		driver.quit();
	}
	

}
