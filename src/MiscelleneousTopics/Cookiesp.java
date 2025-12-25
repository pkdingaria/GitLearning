package MiscelleneousTopics;

import org.openqa.selenium.chrome.ChromeDriver;

public class Cookiesp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().deleteCookieNamed("sessionKey");
		driver.manage().addCookie(null);
		driver.get("https://expired.badssl.com/");
	}

}
