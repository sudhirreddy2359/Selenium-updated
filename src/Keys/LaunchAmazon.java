package Keys;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchAmazon {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

		WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("shoes");
		Thread.sleep(4000);
		e1.sendKeys(Keys.CONTROL+"a");
		Thread.sleep(2000);
		e1.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(2000);
		e1.sendKeys("washing machine");
		Thread.sleep(2000);
		e1.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		e1.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		e1.sendKeys(Keys.BACK_SPACE);
		e1.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(2000);
		e1.sendKeys(Keys.ENTER);
		Thread.sleep(4000);
		
		driver.close();
		
		
		

	}

}
