package questions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowTo_Handle_AutoSuggessions {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		WebElement search=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		search.sendKeys("shoes");
		Thread.sleep(4000);
		List<WebElement> sugession=driver.findElements(By.xpath("//div[@class='two-pane-results-container']/div/div"));	
         int a= sugession.size();
         System.out.println(a);
         
         sugession.get(1).click();
         
         driver.close();
		
		
		
	}

}
