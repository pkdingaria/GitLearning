package dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamicDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.spicejet.com/");
	
		//here we have an xpath which is matching wth multiple elements so we are wrapping whole xpath in () like (xpath)[2] and then giving index
		driver.findElement(By.xpath("//div[@data-testid='to-testID-origin']//div[@class='css-1dbjc4n r-14lw9ot r-11u4nky r-z2wwpe r-1phboty r-rs99b7 r-1loqt21 r-13awgt0 r-ymttw5 r-tju18j r-5njf8e r-1otgn73']")).click();
		driver.findElement(By.xpath("//div[text()='Indore']")).click();
		driver.findElement(By.xpath("(//div[text()='Amritsar'])[1]")).click();
		Thread.sleep(1000);
		System.out.println("Done");
		driver.close();
	
		
	}

}
