package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Amazon_rightclick {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		WebElement s=driver.findElement(By.xpath("(//a[@class='nav-a  '])[6]"));
		
		
		//xpath for text message
		
		//WebElement s=driver.findElement(By.xpath("(//a[.='Bestsellers'])[1]"));
		Actions a=new Actions(driver);
		a.contextClick(s).perform();

	}

}
