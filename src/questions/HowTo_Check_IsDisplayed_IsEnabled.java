package questions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowTo_Check_IsDisplayed_IsEnabled {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		WebElement E=driver.findElement(By.xpath("//a[text()=\"Gmail\"]"));
		boolean a=E.isDisplayed();
		boolean b=E.isEnabled();
		
		System.out.println(a);
		System.out.println(b);
		
//		WebElement E=driver.findElement(By.xpath("(//input[@class='gNO89b'])[2]"));
		boolean c=E.isSelected();
		if(c==false)
		{
			E.click();
		}
		
		System.out.println(c);

	}

}
