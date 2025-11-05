package questions;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShorts_Type1 {

	public static void main(String[] args) throws InterruptedException, IOException {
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

		
		TakesScreenshot ts=driver; //step 1 upcast driver to take creenshort using implict way also we can take in Explicit
		//TakesScreenshot ts=driver; Explicit
		
		File source=driver.getScreenshotAs(OutputType.FILE); //step 2
		//it will used to take sc
		
		File Destination=new File("C:\\Users\\t.reddy3\\source\\repos\\induction\\Selenium\\screensshorts\\sc1"+ Math.random()+".png");
		
		FileHandler.copy(source, Destination);
		
		
		
		
		
		
	}

}
