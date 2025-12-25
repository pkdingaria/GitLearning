package WindowHandles;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowHandle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		driver.findElement(By.xpath("//a[text()='Free Access to InterviewQues/ResumeAssistance/Material']")).click();
		
		// below method is used to store all the windows by theri ids's
		Set<String> windows = driver.getWindowHandles();
		
		// we are using iterator to iterate the id's
		Iterator<String>  it= windows.iterator();
		String parentW = it.next();
		String childW = it.next();
		
		driver.switchTo().window(childW);
		Thread.sleep(2000);
		
		String id =driver.findElement(By.xpath("//p[@class='im-para red']")).getText().split("at")[1].trim().split(" ")[0].trim();
		driver.switchTo().window(parentW);
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(id);
		
		
		
		Thread.sleep(4000);
		driver.close();

	}

}
