package questions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iFrame {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://netbanking.hdfcbank.com/netbanking/");
		WebElement s=driver.findElement(By.xpath("//frame[@name='login_page']"));
		driver.switchTo().frame(s);
		WebElement d=driver.findElement(By.xpath("//input[@class='form-control text-muted']"));
		d.sendKeys("196726534");
		
		
		
		Thread.sleep(4000);
		driver.close();
		

	}

}
