package RelativeLocatorsAndIMPtOpics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;
public class relativrloc {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/#");
		 WebElement name=driver.findElement(By.xpath("(//input[@name='name'])[1]"));
		 System.out.println(driver.findElement(with(By.tagName("label")).above(name)).getText());
		 
		 WebElement DOB = driver.findElement(By.cssSelector("label[for='dateofBirth']"));
		 driver.findElement(with(By.tagName("input")).below(DOB)).click();
		 
		 // this relative locators work with tag name only

		 WebElement ice = driver.findElement(By.xpath("//label[@for='exampleCheck1']"));
		 driver.findElement(with(By.tagName("input")).toLeftOf(ice)).click();
		 
		 WebElement radioO = driver.findElement(By.xpath("//label[@for='exampleFormControlRadio1']"));
		
		 System.out.println( driver.findElement(with(By.tagName("div")).toRightOf(radioO)).getText());
	}

}
