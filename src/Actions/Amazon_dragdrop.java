package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Amazon_dragdrop {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/drag-and-drop/");
		driver.manage().window().maximize();
		WebElement drag=driver.findElement(By.xpath("//div[@id='container-1']"));
		WebElement drop=driver.findElement(By.xpath("//div[@id='div2']"));
		Actions a=new Actions(driver);
		a.dragAndDrop(drag, drop).perform();
		Thread.sleep(4000);
		a.dragAndDrop(drop, drag).perform();
		
		
		Thread.sleep(4000);
		driver.close();
	}

}
