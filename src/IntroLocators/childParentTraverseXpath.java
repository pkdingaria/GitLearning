package IntroLocators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class childParentTraverseXpath {
	
public static void main(String[] args) throws InterruptedException {

	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://www.google.com/");
	
	// we can use navigate method to0 to get the url
	driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
	Thread.sleep(2000);
	
	//we can go back to previous window too
	driver.navigate().back();
	Thread.sleep(2000);
	
	driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
	
	//here is the example of xpath of an element next to an element sibiling relationship
	// here we want xpath of login button, so we are using practice button xpath to get login button xpath by using sibling relation
	System.out.println(driver.findElement(By.xpath("//div/button[1]/following-sibling::button[1]")).getText());
	System.out.println(driver.findElement(By.xpath("//div/button[1]/parent::div/parent::header/div/button[2]")).getText());
	
	// we can also go back to parent too
	
	
}

}
