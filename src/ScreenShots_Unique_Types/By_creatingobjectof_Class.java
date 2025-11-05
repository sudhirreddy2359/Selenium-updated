package ScreenShots_Unique_Types;

import java.io.File;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class By_creatingobjectof_Class {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		WebElement search=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		search.sendKeys("shoes");
		Thread.sleep(4000);
		
		TakesScreenshot s=driver;//step1
		
		File source=driver.getScreenshotAs(OutputType.FILE); //step 2
		
		
		By_creatingobjectof_Class a=new By_creatingobjectof_Class();//step3
		
		File Destination=new File("C:\\Users\\t.reddy3\\source\\repos\\induction\\Selenium\\screensshorts\\sudhir"+a.getClass() +".png");
		
		
		
		
		

	}

}
