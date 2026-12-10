package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	/**
	 * This method is used to fetch data from an Excel file
	 * @param sheetIndex
	 * @param rowIndex
	 * @param cellIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String gettingDataFromExcel(int sheetIndex,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream(IPathExcel.excelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Cell value=wb.getSheetAt(sheetIndex).getRow(rowIndex).getCell(cellIndex);
		DataFormatter df=new DataFormatter();
		return df.formatCellValue(value);
		}
	
		/**
		 * This method is used to write the data to Excel file
		 * @param sheetIndex
		 * @param rowIndex
		 * @param cellIndex
		 * @param cellValue
		 * @throws EncryptedDocumentException
		 * @throws IOException
		 */
	public void writingDataToExcel(int sheetIndex, int rowIndex, int cellIndex, String cellValue) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream(IPathExcel.excelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Cell value=wb.getSheetAt(sheetIndex).getRow(rowIndex).getCell(cellIndex);
		value.setCellValue(cellValue);
		FileOutputStream fos=new FileOutputStream(IPathExcel.excelPath);
		wb.write(fos);
		
		fos.close();
		wb.close();
		fis.close();
		
		
	}

}
