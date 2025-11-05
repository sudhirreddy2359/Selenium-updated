package Data_Driven_Testing_DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class example_1 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream f1=new FileInputStream("C:\\Users\\t.reddy3\\source\\repos\\induction\\Selenium\\Excel Sheet\\sudhir.xlsx");
		Workbook wb=WorkbookFactory.create(f1);
		Sheet s1=wb.getSheet("Login");
		//method 1
	Row UNR=	s1.getRow(1);
	Cell UNP=	UNR.getCell(0);
	String s4=UNP.getStringCellValue();
	System.out.println(s4);
	
	//method 2
 String Password=wb.getSheet("Login").getRow(1).getCell(1).getStringCellValue();
 System.out.println(Password);
		
		
		
	}

}
