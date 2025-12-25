package Synchronization;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String [] names = {"Brocolli","Beans","Pumpkin"};
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		AddToCart(driver, names);
		driver.findElement(By.xpath("//a[@class='cart-icon']")).click();
		//PROCEED TO CHECKOUT
		driver.findElement(By.xpath("//div[@class='action-block']")).click();
		driver.findElement(By.className("promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.className("promoBtn")).click();
		
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		// here this method expecting argument as a locator not webelement i.e we are giving only locator((By.className("promoInfo"))
		w.until(ExpectedConditions.visibilityOfElementLocated(By.className("promoInfo")));
		
		System.out.println(		driver.findElement(By.className("promoInfo")).getText());
	}
	
	public static void AddToCart(WebDriver driver, String [] names) {
		
		int k=0;
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		
		//Used CSS selector by class name
		List<WebElement> Veggiesnames = driver.findElements(By.cssSelector("h4.product-name"));
		
		for(int i=0;i<Veggiesnames.size();i++) {
			
			//here we are getting products name as /Brocolli - 1 Kg and splitting it by -- , so it gives us two sring which we store in a array
			//String 1 = Brocolli , String 2 =  - 1 Kg
			
			String [] veggie =Veggiesnames.get(i).getText().split("-");
			// removing extra space by using trim method
			String formattedName=veggie[0].trim();
			
			List<String> namesList = Arrays.asList(names);
			
			if(namesList.contains(formattedName)) {
				k++;
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				if(k==3)
				{
					break;
				}
				
			}

	}

		
		
	}
	

	

}
