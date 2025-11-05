package questions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowTo_Handle_ShadowDom_ShadowRoot___JS {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.airindia.com/");
		Thread.sleep(4000);
		
		WebElement accept=driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']"));
		accept.click();
		
		//because of JS path we have to store it in Java Script manner and give (return) because it is JS
		
		String a1="return document.querySelector('#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-search-trip > div > div.ai-search-trip-type > ai-radio-group').shadowRoot.querySelector('div > div:nth-child(1) > label')";
		//upcasting driver to Java Script Executor
		
		JavascriptExecutor js=driver;
		
		//we want to perform action on (ExecuteScript) but return type is Object for it 
		//still we need to use WebElement for return type because only action or click
		//will be done in WebElement or WebElements
		
		WebElement b1=(WebElement) js.executeScript(a1);
		b1.click();
		
		
		
	}

}
