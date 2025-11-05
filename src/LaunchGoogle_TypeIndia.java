

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchGoogle_TypeIndia {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		WebElement e=driver.findElement(By.id("APjFqb"));
		e.sendKeys("india");
		e.sendKeys(Keys.ENTER);
		//driver.findElement(By.id("APjFqb")).sendKeys("india");
		
		

	}

}
