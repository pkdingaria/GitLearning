package ImPTopics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestion {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("Shirt");
		Thread.sleep(2000);
		//here we are storing all the suggestions in list of web element
	List<WebElement> suggestions =	driver.findElements(By.xpath("//li"));
	
	for(int i =0;i<suggestions.size();i++) {
		System.out.println(suggestions.get(i).getText());
		
	}
	

	for(WebElement suggestion : suggestions ) {
		if(suggestion.getText().equalsIgnoreCase("shirt for boys"))
		{

			suggestion.click();
			Thread.sleep(2000);
			System.out.println("Shirt selectced");
						
		}
		break;
	}
		Thread.sleep(2000);
		driver.close();
	}
	

}
