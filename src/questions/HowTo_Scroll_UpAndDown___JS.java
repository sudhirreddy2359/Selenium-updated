package questions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowTo_Scroll_UpAndDown___JS {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		WebElement a=driver.findElement(By.linkText("Amazon Science"));
		
		
		Point b=a.getLocation();
		int c=b.getX();
		int d=b.getY();
		
		//step 1: upcasting driver to javascriptexecutor
		
	    JavascriptExecutor js =driver;
	   // js.executeScript("window.scrollBy(0,"+d+")"); //wee need to write script here
	    js.executeScript("window.scrollBy("+c+","+d+")");
		
		
		

	}

}
