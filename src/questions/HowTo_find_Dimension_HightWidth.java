package questions;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowTo_find_Dimension_HightWidth {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.com");
		WebElement a=driver.findElement(By.linkText("Amazon Science"));
		driver.manage().window().maximize();
		
		Dimension b=a.getSize();
		int x=b.getHeight();
		int y=b.getWidth();
		
		System.out.println(x);
		System.out.println(y);
		
		
		
		
	}

}
