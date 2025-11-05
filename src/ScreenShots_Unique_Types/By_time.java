package ScreenShots_Unique_Types;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class By_time {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		WebElement search=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		search.sendKeys("shoes");
		Thread.sleep(4000);
		
		
		Date d1=new Date();
		Date d2=new Date(d1.getTime());
		System.out.println(d2);
		
		String d3=d2.toString();
		String day=d3.substring(0, 3);
		String month=d3.substring(4, 7);
		String date=d3.substring(8, 10);
		String hours=d3.substring(11, 13);
		String minutes=d3.substring(14, 16);
		
		String d4=month.concat("  ").concat(day).concat("  ").concat(date).concat("  ").concat(hours).concat("  ").concat(minutes).concat("  ");
		
		
		
		
		
		TakesScreenshot sc=driver;//step 1
		File source=driver.getScreenshotAs(OutputType.FILE);//step2
		File destnation =new File("C:\\Users\\t.reddy3\\source\\repos\\induction\\Selenium\\screensshorts"+new By_time().getClass()+d4  +".png");
		
		FileHandler.copy(source, destnation);
		
	}

}
