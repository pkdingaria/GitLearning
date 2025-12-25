package FlightE2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SpiceFlightSearch {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.spicejet.com/");
		Thread.sleep(2000);
		//	driver.findElement(By.xpath("//div[text()='Senior Citizen']")).click();
		Actions actions = new Actions(driver);

		// Move to an offset coordinate in the page (e.g., 100, 100 pixels from top-left corner)
		actions.moveByOffset(100, 100).perform();
		driver.findElement(By.xpath("(//div[@class='css-1dbjc4n r-1awozwy r-18u37iz r-1wtj0ep'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Amritsar']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Bhopal']")).click();
		// 
		driver.findElement(By.xpath("//div[text()='23']")).click();
		
		if(driver.findElement(By.xpath("//div[text()='Select Date']")).isEnabled()) {
			System.out.println("Return date is enabled");
		}
		else {
			System.out.println("Return date is disabled");
		}
		Thread.sleep(3000);
		
		
		driver.findElement(By.xpath("//div[@class='css-1dbjc4n r-1awozwy r-z2wwpe r-1loqt21 r-18u37iz r-1777fci r-d9fdf6 r-1w50u8q r-ah5dr5 r-1otgn73']")).click();
		Thread.sleep(8000);
		driver.quit();
		

	}

}
