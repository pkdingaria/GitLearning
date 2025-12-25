package IntroLocators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class extractString {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String name = "rohit";

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		// here we are calling method to get and enter password
		String actual = pass(driver);
		driver.get("https://rahulshettyacademy.com/locatorspractice//");

		driver.findElement(By.linkText("Forgot your password?")).click();

		Thread.sleep(2000);
//here we are using parent child xpath traverse to click on go to login button
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();

		// Css selector using id
		driver.findElement(By.cssSelector("input#inputUsername")).sendKeys("rahul");

		// Css selector using partial text here we use "*" before equals and enters
		// partial attribute value
		driver.findElement(By.cssSelector("input[placeholder*='Pass']")).sendKeys(actual

				.split(actual));
		Thread.sleep(2000);
		// Xapth using @contains for partial text here we use "*" before equals and
		// enters partial attribute value like ("//input[contains(@value,'rmbr')
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();

	}

	public static String pass(WebDriver driver) throws InterruptedException {

		driver.get("https://rahulshettyacademy.com/locatorspractice//");
		// If we have a as tagname and href as attribute then we an use LinkText locator
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[class*='reset']")).click();
		String text = driver.findElement(By.xpath("//p[1]")).getText();
		// here we are spilting text into by' text and it returns us array that's why we
		// are storing it in array which gives passi[0], passi[1]
		String passi[] = text.split("'");

		// here again we are splitting text and this time our password is stored on
		// index[0]
		String passw = passi[1].split("'")[0];

		return passw;

	}

}
