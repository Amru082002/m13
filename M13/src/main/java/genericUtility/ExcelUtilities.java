package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtilities {
public String toReadDataFromExcel(String sheetname,int rowNum,int cellNum) throws EncryptedDocumentException, IOException {
	FileInputStream fis1=new FileInputStream
			("./src\\test\\resources\\m13.xlsx");
	Workbook wb = WorkbookFactory.create(fis1);
	String value = wb.getSheet(sheetname).getRow(rowNum)
			.getCell(cellNum).getStringCellValue();
	return value;
}
}
