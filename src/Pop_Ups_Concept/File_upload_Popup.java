package Pop_Ups_Concept;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class File_upload_Popup {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://grotechminds.com/registration/");
		WebElement file=driver.findElement(By.xpath("//input[@id='file']"));
		file.sendKeys("C:\\Users\\t.reddy3\\Downloads\\434474.doc");
		Thread.sleep(4000);
		
	}

}
