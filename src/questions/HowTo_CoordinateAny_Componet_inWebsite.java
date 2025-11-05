package questions;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowTo_CoordinateAny_Componet_inWebsite {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		WebElement a=driver.findElement(By.linkText("Amazon Science"));
		driver.manage().window().maximize();
		
		
		Point place=a.getLocation();
		int b=place.getX();
		int c=place.getY();
		System.out.println(b);
		System.out.println(c);
		
		
		Dimension d=a.getSize();
		int height=d.getHeight();
		int width=d.getWidth();
		
		System.out.println("height is: "+height+" ,  width is: "+width);
		
		
		
		
		
		
		
	}

}
