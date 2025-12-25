package CheckboxCalenders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

public class checkboxAssertCalender {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.spicejet.com/");
		driver.findElement(By.xpath("(//div[@class='css-1dbjc4n r-7o8qx1'])[2]")).click();
		Actions actions = new Actions(driver);

		// Move to an offset coordinate in the page (e.g., 100, 100 pixels from top-left corner)
		actions.moveByOffset(100, 100).perform();
		driver.findElement(By.xpath("//div[text()='Passengers']")).click();

		for(int i=1;i<6;i++) {
			driver.findElement(By.xpath("//div[@data-testid='Adult-testID-plus-one-cta']")).click();
		}
		// 
		driver.findElement(By.xpath("//div[@data-testid='home-page-travellers-done-cta']")).click();
		Thread.sleep(2000);

		// it will fail if string doesn't match
		//		Assert.assertEquals(driver.findElement(By.xpath("(//div[@class='css-76zvg2 css-bfa6kz r-homxoj r-ubezar'])[2]")).getText(), " 0 Adults");

		Assert.assertEquals(driver.findElement(By.xpath("(//div[@class='css-76zvg2 css-bfa6kz r-homxoj r-ubezar'])[2]")).getText(), "6 Adults");


		Thread.sleep(2000);
	}

}
