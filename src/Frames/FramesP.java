package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FramesP {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				WebDriver driver = new ChromeDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.get("https://jqueryui.com/droppable/");

				Thread.sleep(3000);
				
				driver.switchTo().frame(0);
				//driver.switchTo().frame(driver.findElement(By.xpath("//div[@id='draggable']")));
				WebElement Source = driver.findElement(By.xpath("//div[@id='draggable']"));
				WebElement target = driver.findElement(By.xpath("//div[@id='droppable']"));
				
				Actions dragdrop = new Actions(driver);
				dragdrop.dragAndDrop(Source, target).build().perform();
				
				// To again switch to windows we use this
				driver.switchTo().defaultContent();
				
				
				
				Thread.sleep(4000);
				driver.close();


	}

}
