package IntroLocators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice//");
		driver.findElement(By.id("inputUsername")).sendKeys("jsgj");
		driver.findElement(By.name("inputPassword")).sendKeys("kgzkvngks");
		
		/* here we have 2 classnames for class attribute "submit signInBtn" if we use this then we will get error, so for successfull locator we have 
		to use single class name either "submit" or  "signInBtn" */
		driver.findElement(By.className("signInBtn")).click();
		
		/*For CSS selector suppose we have outer code <p class="error">* Incorrect username or password </p> so here for css selector
		For Class --> tagname.class --> p.error
		<input type="text" placeholder="Username" id="inputUsername" value="">
		For ID --> tagname# id --> input#inputUsername
	*/
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		
		// If we have a as tagname and href as attribute then we an use LinkText locator
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		// here we are giving thread.sleep cause page is loaded 
		
		//Css selector by tagname[ input[placeholder='Name']" ]
		driver.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys("John");
		
		//Css selector by index if we have any attribute with multiple same values
		driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("john@rsa.com");
		
		// Using x path as locator  //input[@placeholder='Name']
		driver.findElement(By.xpath("//input[@placeholder='Email']")).clear();
		
		// Xpath using index
		driver.findElement(By.xpath("//input[@type='text'][2]")).sendKeys("john@yopmail.com");
		
		// Xpath using index of tagname
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("9691111508");
		
		// We can directly use classname to in case of css selector
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		
		// CSS selector  using index of tagname
	    System.out.println(	driver.findElement(By.cssSelector("form p")).getText());
		
		
		

		
		
		//driver.quit();
		
		
	}

}
