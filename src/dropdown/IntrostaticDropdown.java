package dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class IntrostaticDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement brthday = driver.findElement(By.xpath("//select[@name='birthday_day']"));
		Select s = new Select(brthday);
		
		// We use select class to handle dropdown and it has multiple methods used below
		s.selectByContainsVisibleText("7");
		String SelectedOption = s.getFirstSelectedOption().getText();
		System.out.println(SelectedOption);
		
		s.selectByValue("3");
		String SelectedOption2 = s.getFirstSelectedOption().getText();
		System.out.println(SelectedOption2);
		
		s.selectByIndex(9);
		String SelectedOption3 = s.getFirstSelectedOption().getText();
		System.out.println(SelectedOption3);

	}

}
