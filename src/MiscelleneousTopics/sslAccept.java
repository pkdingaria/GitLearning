package MiscelleneousTopics;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class sslAccept {

	public static void main(String[] args) {
		
		// Chrome option class has methods to control and set the behaviour of browser
		ChromeOptions option = new ChromeOptions();
		option.setAcceptInsecureCerts(true);
		
		
		// we have to pass the option argument in chrome driver object to set the behaviour of browser
		ChromeDriver driver = new ChromeDriver(option);
		driver.get("https://expired.badssl.com/");
		System.out.println(driver.getTitle());
		
		

	}

}
