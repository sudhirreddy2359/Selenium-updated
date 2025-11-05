package LinkText_PartialLinkText;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launchgmail_linktext_partialLinkText{

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.apollopharmacy.in");
		
		//link text
		//WebElement gmail=driver.findElement(By.linkText("Bestsellers")); 
		//gmail.click();
		//Thread.sleep(5000);
		
		//partial link text
		WebElement gma=driver.findElement(By.partialLinkText("Find Doc")); 
		gma.click();
		Thread.sleep(5000);
		
		

	}

}
