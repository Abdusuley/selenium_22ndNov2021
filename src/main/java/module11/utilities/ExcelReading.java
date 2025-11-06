package module11.utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReading {

	public static Workbook wb;
	public static Sheet sh;
	
	public static void setupExcel(String path, String sheetName) throws Exception {
		
		//Locate the file
		FileInputStream fis = new FileInputStream(path);
		
		//Open the Worbook
		wb = WorkbookFactory.create(fis);
		
		sh = wb.getSheet(sheetName);
	}
		
	public static String getData(int row, int col) {
		
		String dataSet = sh.getRow(row).getCell(col).toString();
		
		return dataSet;
		
	}
		
	}
	









