package ecommerceAddToCart;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddtoCart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String [] names = {"Brocolli","Beans","Pumpkin"};
		int k=0;
		WebDriver driver = new ChromeDriver();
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

}}
