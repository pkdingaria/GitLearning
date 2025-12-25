package RelativeLocatorsAndIMPtOpics;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class PartialScreenshotHeightandWidth {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/#");
		
		// here we are opening a new window tab
		driver.switchTo().newWindow(WindowType.TAB);
		
		// Before entering any thing into new tab we have to switch means to go on new window to perform any operation
		Set<String> win = driver.getWindowHandles();
		Iterator<String> it = win.iterator();
		String parent=it.next();
		String child = it.next();
		
		driver.switchTo().window(child);
		driver.get("https://rahulshettyacademy.com/");
		String text = driver.findElement(By.xpath("//a[text()='Sign Up']")).getText();
		driver.switchTo().window(parent);
		WebElement name=driver.findElement(By.xpath("(//input[@name='name'])[1]"));
		name.sendKeys(text);
		File ss = name.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(ss, new File("tt.png"));
		System.out.println(name.getRect().getDimension().getHeight());
		System.out.println(name.getRect().getDimension().getWidth());
		
		

	}

}
