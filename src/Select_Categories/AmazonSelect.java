package Select_Categories;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AmazonSelect {
public static void main(String[] args) throws InterruptedException {
	
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		WebElement e=driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
		Select s=new Select(e);
		
		//Three types of select 
		
		//s.selectByValue("search-alias=nowstore");
		//s.selectByVisibleText("Amazon Devices");
		s.selectByIndex(6);
		

		Thread.sleep(6000);
		driver.close();
		
		
}
}
