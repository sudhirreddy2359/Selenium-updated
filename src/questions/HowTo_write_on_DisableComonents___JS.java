package questions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowTo_write_on_DisableComonents___JS {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		WebElement a=driver.findElement(By.linkText("Amazon Science"));
		
		
		//upcasting driver to javascript executor
		JavascriptExecutor js=driver;
		js.executeScript("argument[0].removeAttribute('disabled')", a);
		a.sendKeys("sudhir");

	}

}
