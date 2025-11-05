package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebooklogin {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement e=driver.findElement(By.id("email"));
		e.sendKeys("980711933");
		e.sendKeys(Keys.CONTROL+"a");
		e.sendKeys(Keys.CONTROL+"c");
		WebElement e2=driver.findElement(By.id("pass"));
		e2.sendKeys(Keys.CONTROL+"v");
		

	}

}
