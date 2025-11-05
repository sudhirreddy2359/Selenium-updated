package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_relative {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		WebElement find=driver.findElement(By.xpath("(//input)[5]"));
		find.sendKeys("shoes");
		WebElement search=driver.findElement(By.xpath("(//input)[6]"));
		search.click();

	}

}
