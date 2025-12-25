package actiosClassMouseAndKeyboardOperations;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AmazonActions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		//driver.findElement(By.className("a-button a-button-primary a-span12")).click();
		Actions a = new Actions(driver);
		// We use action class to perform mouse and keyboard operations, to do it we are creating a action class object and passing driver object in it
		WebElement move = driver.findElement(By.xpath("//div[@class='nav-search-field ']"));
		
		
		// Step below is called composite actions we are doing multiple actions in a single step
		// build().perform(); is mandatory for this actions
		a.moveToElement(move).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().build().perform();
		
		// here we are right clicking to an element
		a.moveToElement(driver.findElement(By.id("nav-link-accountList"))).contextClick().build().perform();
		Thread.sleep(4000);
		driver.close();
		
	}

}
