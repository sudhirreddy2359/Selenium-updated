package questions;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowTo_Check_Link_isBroken_OrNot {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		Thread.sleep(3000);
		List<WebElement> a=driver.findElements(By.tagName("a"));
		System.out.println(a);
		
		int count=a.size();
		System.out.println(count);
		for(int i=0;i<count;i++)
		{
			WebElement link=a.get(i);
			String url=link.getDomAttribute("href");
			System.out.println(url);	
			verifythelink(url);
			}
		}
		static void verifythelink(String ul) throws IOException
		{
			try
			{
			URL l1=new URL(ul);
			HttpURLConnection c1=(HttpURLConnection) l1.openConnection();
			if(c1.getResponseCode()==200)
			{
				System.out.println("link is valid"+c1.getResponseMessage());
			}
			else
			{
				System.out.println("link is not valid"+c1.getResponseMessage());
			}
	}
		catch(MalformedURLException m1)
			{
			System.out.println("exception handled");
			}
		}

	}


