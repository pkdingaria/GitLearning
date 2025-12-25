package AdvanceTopics;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintingLinksLimitingWebDriverScope {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		 
		//System.out.println(driver.findElement(By.className("a-button-text")).isDisplayed());
	//Printing the size of the links present in the webpage
	/*	if(driver.findElement(By.className("a-button-text")).isDisplayed()) {
			driver.findElement(By.className("a-button-text")).click();
		}*/
				
		Thread.sleep(4000);
		System.out.println(driver.findElements(By.tagName("a")).size());
		
		//Limiting the scope of driver to footer section only
		WebElement footer= driver.findElement(By.xpath("//div[@class='navFooterVerticalColumn navAccessibility']"));
		
		// applying it
		
		System.out.println(footer.findElements(By.tagName("a")).size());
		
		// applying scope to footer
		WebElement columnsection=footer.findElement(By.xpath("(//div[@class='navFooterLinkCol navAccessibility'])[2]"));
		//storing all links
		System.out.println(columnsection.findElements(By.tagName("a")).size());
		List<WebElement> column= columnsection.findElements(By.tagName("a"));
		
		for(int i =0;i<column.size();i++) {
			String clickall = Keys.chord(Keys.LEFT_CONTROL,Keys.ENTER);
			column.get(i).sendKeys(clickall);		
		}
		
		Set<String> windows= driver.getWindowHandles();
		
		Iterator<String> it=windows.iterator();
		while(it.hasNext()) {
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
			
		}
		
		Thread.sleep(4000);
	   driver.quit();
	}

}
