package IntroLocators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class first {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.youtube.com/?feature=ytca");
	System.out.println(driver.getTitle());
	driver.quit();
	}

}
