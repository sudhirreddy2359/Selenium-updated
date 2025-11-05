package Auto_sugessions_Using_findElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google_AutoSugession {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		WebElement search=driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
		search.sendKeys("india");
		Thread.sleep(3000);
		
		//take from grand parent,parent,child
		
		List<WebElement> suggessions =driver.findElements(By.xpath("//div[@class='OBMEnb']/ul/li"));
		
//		int a=suggessions.size();
//		System.out.println(a);
		
		suggessions.get(1).click();
		Thread.sleep(3000);
		
		
		
		
		
		
		

	}

}
