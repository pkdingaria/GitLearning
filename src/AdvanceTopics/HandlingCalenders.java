package AdvanceTopics;

import java.util.List;

import org.apache.hc.core5.util.Asserts;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class HandlingCalenders {

	public static void main(String[] args) throws InterruptedException {
		
		String date ="12";
		String month ="4";
		String year ="2025";
		
		String [] deldate= {month,date,year};
		
		System.out.println("Handeled character");
		System.out.println("Handeled ");
		
		
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.cssSelector(".react-date-picker__calendar-button")).click();
		////button[@class='react-calendar__navigation__label']
		driver.findElement(By.cssSelector(".react-calendar__navigation__label__labelText")).click();
		driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']")).click();
		driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
		driver.findElements(By.cssSelector(".react-calendar__year-view__months__month")).get(Integer.parseInt(month)-1).click();
		//driver.findElements(By.xpath("//div[@class='react-calendar__year-view__months']")).get(Integer.parseInt(month)-1).click();
		driver.findElement(By.xpath("//abbr[text()='"+date+"']")).click();
		
		List<WebElement> wholedate = driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));
		
		for(int i=0;i<wholedate.size();i++) {
			
			System.out.println(wholedate.get(i).getAttribute("value"));
			Assert.assertEquals(wholedate.get(i).getAttribute("value"), deldate[i] );
		}
		
		Thread.sleep(3000);
		driver.quit();
	}

}
