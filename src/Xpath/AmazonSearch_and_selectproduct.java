package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearch_and_selectproduct {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		WebElement find=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		find.sendKeys("shirt"+ Keys.ENTER);
		WebElement clickk=driver.findElement(By.xpath("(//a[@class='a-link-normal s-no-outline'])[1]"));
		clickk.click();
		Thread.sleep(4000);
		driver.close();
	}

}

