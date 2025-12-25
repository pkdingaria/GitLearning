package Alert;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAlert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.name("enter-name")).sendKeys("Rohit");
		driver.findElement(By.id("alertbtn")).click();
		//alertbtn
		// We can't handle alert by using html code cause this are devloped using javascript so we have diff method for it in selenium
		System.out.println(driver.switchTo().alert().getText());
		// here we are accepting alert i.e clicking on OK
		driver.switchTo().alert().accept();
		driver.findElement(By.id("confirmbtn")).click();
		// here we are dismissing alert
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().dismiss();
		Thread.sleep(2000);
		driver.close();
	}

}
