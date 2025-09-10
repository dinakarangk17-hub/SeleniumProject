package NewPackageTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {
	
	static Workbook workbook;
	static Sheet sheet;
	
	public static void setExcelFile(String excelPath, String sheetName) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream(excelPath);
		
		workbook = WorkbookFactory.create(fis);
		sheet = workbook.getSheet(sheetName);
	}
	
	public static String getCellData(int rowNo, int colNo) {
		
		Cell cell = sheet.getRow(rowNo).getCell(colNo);
		return cell.toString();
			
	}
	
	public static int getRowCount() {
		return sheet.getPhysicalNumberOfRows();
	}
	


}
