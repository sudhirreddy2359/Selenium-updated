import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().minimize();
		driver.get("https://www.google.com");
		List<WebElement> e2=driver.findElements(By.tagName("a"));
		int Size=e2.size();
		System.out.println(Size);
		for(int i=0;i<Size;i++) {
		WebElement G=e2.get(i);
		String link=G.getDomAttribute("href");
		String name=G.getText();
		System.out.println(link);
		System.out.println(name);
		}
		
		
		
	}

}
