package Pop_Ups_Concept;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Application_based_PopUps {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/ap/signin?openid.pape.max_auth_age=900&openid.return_to=https%3A%2F%2Fwww.amazon.in%2Fgp%2Fyourstore%2Fhome%3Fpath%3D%252Fgp%252Fyourstore%252Fhome%26signIn%3D1%26useRedirectOnSuccess%3D1%26action%3Dsign-out%26ref_%3Dnav_AccountFlyout_signout&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
		WebElement login=driver.findElement(By.xpath("//input[@name='email']"));
		login.sendKeys("9807119933" + Keys.ENTER);
		WebElement password=driver.findElement(By.id("ap_password"));
		password.sendKeys("Sudhir@11224"+Keys.ENTER);
		
		WebElement search=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		search.sendKeys("shoes" + Keys.ENTER);
		Thread.sleep(2000);
		
		WebElement select=driver.findElement(By.xpath("(//div[@class='a-section s-color-swatch-container s-color-swatch-container-left-aligned s-quick-view-text-align-start'])[1]"));
		select.click();
		
		WebElement wishlist=driver.findElement(By.xpath("//input[@id='add-to-wishlist-button-submit']"));
		wishlist.click();
		
		
		
		
		//Thread.sleep(4000);
		
		//driver.close();
		
		
	}

}
