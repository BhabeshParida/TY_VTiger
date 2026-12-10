package practive.datadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataBackToExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("C:\\TestData\\TC-1.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheetAt(0);
		Row r=sh.getRow(1);
		Cell c=r.createCell(4);
		c.setCellValue("Pass");
		FileOutputStream fos=new FileOutputStream("C:\\TestData\\TC-1.xlsx");
		wb.write(fos);
		wb.close();
		fis.close();
		System.out.println("Data Written to Excel sucessfully");
		
	}

}
