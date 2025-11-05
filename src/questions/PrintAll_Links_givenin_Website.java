package questions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintAll_Links_givenin_Website {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().minimize();
		driver.get("https://www.google.com");
		List<WebElement> e2=driver.findElements(By.tagName("a"));
	int h=	e2.size();
		System.out.println(h);
		
		
		//for loop we are using to print all the links
		for(int i=0;i<h;i++) {
		WebElement j=e2.get(i);
		
		//to get link we are using getDomAttribte
			String links	=j.getDomAttribute("href");//href is attribute name only present in the tag so we used href
			String texts=j.getText();
			
			System.out.println(links);
			System.out.println(texts);
		
		}
		
		
		
		
		
		

	}

}
