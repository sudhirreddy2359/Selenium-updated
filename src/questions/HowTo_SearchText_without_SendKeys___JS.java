package questions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowTo_SearchText_without_SendKeys___JS {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
		
		JavascriptExecutor js=driver;
		
		js.executeScript("arguments[0].value='shoes'", e1);
		
		
		
		
		
		//e1.sendKeys("shoes");
		Thread.sleep(4000);
	}

}
