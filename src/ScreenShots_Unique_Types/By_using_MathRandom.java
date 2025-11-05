package ScreenShots_Unique_Types;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class By_using_MathRandom {

	public static void main(String[] args) throws InterruptedException, IOException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		WebElement search=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		search.sendKeys("shoes");
		Thread.sleep(4000);
		
		
		TakesScreenshot ts=driver;//step 1
		
		File source=driver.getScreenshotAs(OutputType.FILE); //step 2
		
		File destination=new File("C:\\Users\\t.reddy3\\source\\repos\\induction\\Selenium\\screensshorts\\sudhir"+ Math.random()+".png");
		
		FileHandler.copy(source, destination);
		
		driver.close();
		
		
		
		

	}

}
