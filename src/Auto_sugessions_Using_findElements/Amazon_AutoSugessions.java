package Auto_sugessions_Using_findElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon_AutoSugessions {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		WebElement search=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		search.sendKeys("shoes");
		Thread.sleep(4000);
		
		List<WebElement> suggession=driver.findElements(By.xpath("//div[@class='two-pane-results-container']/div/div"));
		int a=suggession.size()	;	
		System.out.println(a);
		suggession.get(1).click();

		
		driver.close();
	}

}
