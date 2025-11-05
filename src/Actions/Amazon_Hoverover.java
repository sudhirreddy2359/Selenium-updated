package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Amazon_Hoverover {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		
		//xpath for text message
		//WebElement s=driver.findElement(By.xpath("(//a[@class='nav-a  '])[6]"));

		WebElement s=driver.findElement(By.xpath("//span[.='Prime']"));
		Actions a=new Actions(driver);
		a.moveToElement(s).perform();
		

	}

}
