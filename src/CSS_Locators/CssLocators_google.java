package CSS_Locators;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssLocators_google {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		
		//#id
//		WebElement a=driver.findElement(By.cssSelector("#APjFqb"));
//		a.sendKeys("india" + Keys.ENTER);
		
		//classname
//		WebElement a=driver.findElement(By.cssSelector(".gLFyf"));
//		a.sendKeys("india");
		
		//tagname and classname
//		WebElement a=driver.findElement(By.cssSelector("textarea.gLFyf"));
//		a.sendKeys("india");
		
		//tagname,AN and AV
//		WebElement a=driver.findElement(By.cssSelector("textarea[class='gLFyf']"));
//		a.sendKeys("india");
		
		//tagname,classname,AN and AV
//		WebElement a=driver.findElement(By.cssSelector("textarea.gLFyf[class='gLFyf']"));
//		a.sendKeys("india");
		
		//with the help of caret symbol(^)
		WebElement a=driver.findElement(By.cssSelector("textarea[class^='gL']"));
		a.sendKeys("india"+ Keys.ENTER);
		Thread.sleep(4000);
		
		Set<String> e=driver.getWindowHandles();
		
		
		driver.close();
		
		
	}

}
