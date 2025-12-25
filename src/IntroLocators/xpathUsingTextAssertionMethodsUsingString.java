package IntroLocators;

import java.time.Duration;

import org.apache.hc.core5.util.Asserts;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class xpathUsingTextAssertionMethodsUsingString {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String name="mohit";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.get("https://rahulshettyacademy.com/locatorspractice//");
				
				//Css selector using id
				driver.findElement(By.cssSelector("input#inputUsername")).sendKeys(name);
				
				// Css selector using partial text here we use "*" before equals and enters  partial attribute value
				driver.findElement(By.cssSelector("input[placeholder*='Pass']")).sendKeys("rahulshettyacademy");
				
				driver.findElement(By.id("chkboxOne")).click();
				driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
				
				//Here we are using assert to compare the results with expected
				
			Thread.sleep(2000);
			
				//driver.findElement(By.xpath("//div[@class='login-container']/h2")).getText();
			//here we are not hardcoding the value we are using variable here
			Assert.assertEquals(driver.findElement(By.xpath("//div[@class='login-container']/h2")).getText(), "Hello "+name+",");
			
			// we are intentionally failing it to understand the assert 
			//Assert.assertEquals(driver.findElement(By.xpath("//p")).getText(), "shhhh,");
			
			// we are using now xpath as text function
			driver.findElement(By.xpath("//button[text()='Log Out']")).click();

	}

}
