package practive.datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataBasedOnCondition {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		String ExpectedTestId="CON_003";
		String data1 = null,data2 = null,data3 = null,data4 = null,data5 = null,data6 = null;
		boolean flag=false;
		FileInputStream fis=new FileInputStream("C:\\TestData\\Vtiger.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Contacts");
		
		int rowCount=sh.getLastRowNum();
		
		for(int i=0; i<=rowCount; i++) {
			String data="";
			try {
				data=sh.getRow(i).getCell(0).toString();
				if(data.equals(ExpectedTestId)) {
					flag=true;
					
					data1=sh.getRow(i).getCell(1).toString();
					data2=sh.getRow(i).getCell(2).toString();
					data3=sh.getRow(i).getCell(3).toString();
					data4=sh.getRow(i).getCell(4).toString();
					data5=sh.getRow(i).getCell(5).toString();
					data6=sh.getRow(i).getCell(6).toString();
				}
			}
			catch (Exception e) {
				
			}
		}
			if(flag==true) {
				System.out.println(data1);
				System.out.println(data2);
				System.out.println(data3);
				System.out.println(data4);
				System.out.println(data5);
				System.out.println(data6);

				
			}else {
				System.out.println(ExpectedTestId+" is not available");
			}
			
		}
		
		
	}

