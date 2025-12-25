package IntroLocators;

import java.time.Duration;

import org.apache.hc.core5.util.Asserts;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/locatorspractice//");
		
				driver.findElement(By.linkText("Forgot your password?")).click();
				
				Thread.sleep(2000);
	 //here we are using parent child xpath traverse to click on go to login button
				driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
				
				//Css selector using id
				driver.findElement(By.cssSelector("input#inputUsername")).sendKeys("rahul");
				
				// Css selector using partial text here we use "*" before equals and enters  partial attribute value
				driver.findElement(By.cssSelector("input[placeholder*='Pass']")).sendKeys("rahulshettyacademy");
				Thread.sleep(2000);
				// Xapth using @contains for partial text here we use "*" before equals and enters  partial attribute value like ("//input[contains(@value,'rmbr')
				driver.findElement(By.id("chkboxOne")).click();
				driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
			

				Thread.sleep(2000);
				System.out.println(driver.findElement(By.xpath("//div/p")).getText());
				

	}

}
