package Data_Driven_Testing_DDT;

import java.io.FileInputStream;
import java.io.IOException;


import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonLogin_String_ByDDT {

	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		
		FileInputStream f1=new FileInputStream("C:\\Users\\t.reddy3\\source\\repos\\induction\\Selenium\\Excel Sheet\\sudhir.xlsx");   //file path
		Workbook wb=WorkbookFactory.create(f1);   //open the sheet
		Sheet s1=wb.getSheet("Login");  //find the sheet by name
		//method 1
	Row UNR=	s1.getRow(1);   //get row by the reference variable of row  get cell
	Cell UNP=	UNR.getCell(0); //get cell by the reference variable of cell getStringCellValue();
	String Username=UNP.getStringCellValue();
	System.out.println(Username);
	
	//method 2
 String Password=wb.getSheet("Login").getRow(1).getCell(1).getStringCellValue();
 System.out.println(Password);
 

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/ap/signin?ie=UTF8&ie=UTF8&openid.pape.max_auth_age=900&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&fromAuthPrompt=1&openid.pape.preferred_auth_policies=SinglefactorWithPossessionChallenge&openid.return_to=https%3A%2F%2Fwww.amazon.in%2Fap%2Fcnep%3Fie%3DUTF8%26orig_return_to%3Dhttps%253A%252F%252Fwww.amazon.in%252Fyour-account%26openid.assoc_handle%3Dinflex%26pageId%3Dinflex&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.ns.pape=http%3A%2F%2Fspecs.openid.net%2Fextensions%2Fpape%2F1.0&fct=Fct%7CRwF13zzE-yrzCspukRhq7bK-CcWpFeldowARU-kYIeIZ7LXzf6AR_Lx2jO-VWjX52BAuLqzDHKedB13IbZC4Ce4vYkYMD30Q43H1NhhCkbtnPg6CoiVzqAWBQn9pAn0FOMQpJEjTHHxEaYWA8UNEI_Xj3tkxq0WrjFZeJRw7L_ulkkbf6RxhmGISd-YhNuclq0qsMKDUz9peyn9Sgvk6g1UC9NPaY3C0zL6isYbZoqS3A2XErdmggAy13_SUnmajgS1zIin8LTFlTEoOX4CaYCl8XC1GBQg0Wnqpi-Q42qTLOcQ&intercept=false&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0&switch_account=signin&ignoreAuthState=1&disableLoginPrepopulate=1&ref_=ap_sw_aa");
		WebElement username=	driver.findElement(By.name("email"));
		//WebElement username=driver.findElement(By.xpath("(//input)[10]"));
		username.sendKeys(Username);
		Thread.sleep(3000);
		WebElement cnt=driver.findElement(By.id("continue"));
		cnt.click();
		WebElement password=driver.findElement(By.id("ap_password"));
		password.sendKeys(Password);
		WebElement signin=driver.findElement(By.id("signInSubmit"));
		signin.click();
		

	}

}
