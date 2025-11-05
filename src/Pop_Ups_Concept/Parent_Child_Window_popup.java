package Pop_Ups_Concept;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Parent_Child_Window_popup {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
	WebElement a=driver.findElement(By.xpath("//input[@class='Pke_EE']"));
	a.sendKeys("shoes" + Keys.ENTER);
	Thread.sleep(4000);
	WebElement s=driver.findElement(By.xpath("(//a[@class='rPDeLR'])[2]"));
	s.click();
	Thread.sleep(4000);
	
	
	Set<String> pcid=driver.getWindowHandles();
	System.out.println(pcid);
	//iterators will seperate two parent and child id's
	Iterator<String> id=pcid.iterator();
	String Pid=id.next();
	String Cid=id.next();
	driver.switchTo().window(Cid);
	
	WebElement cart=driver.findElement(By.xpath("//button[@class='QqFHMw vslbG+ In9uk2']"));
	cart.click();
	
	Thread.sleep(4000);
	
	driver.close();
	
	
	
	
	
	
	
	
	
	}

}
