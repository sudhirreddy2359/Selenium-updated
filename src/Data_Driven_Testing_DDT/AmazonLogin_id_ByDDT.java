package Data_Driven_Testing_DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;

public class AmazonLogin_id_ByDDT {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream f1=new FileInputStream("C:\\Users\\t.reddy3\\source\\repos\\induction\\Selenium\\Excel Sheet\\sudhir.xlsx");
		Workbook wb=WorkbookFactory.create(f1);
		
		
	
	String username=	NumberToTextConverter.toText(wb.getSheet("Login").getRow(2).getCell(0).getNumericCellValue());
	String password=NumberToTextConverter.toText(wb.getSheet("Login").getRow(2).getCell(1).getNumericCellValue());
	
	System.out.println(username);
	System.out.println(password);
	
		
		
		
		
		
		
	}

}
