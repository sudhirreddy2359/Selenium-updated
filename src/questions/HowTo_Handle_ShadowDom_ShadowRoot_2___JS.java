package questions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowTo_Handle_ShadowDom_ShadowRoot_2___JS {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/shadow-dom/");
		Thread.sleep(3000);
		
		String a1="return document.querySelector('#tripTypeContainer').shadowRoot.querySelector('#radio0')";
		
		
		JavascriptExecutor a2=driver;
		WebElement a3=(WebElement) a2.executeScript(a1);
		
		a3.click();
		

	}

}
