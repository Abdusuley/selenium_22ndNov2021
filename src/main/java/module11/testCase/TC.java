package module11.testCase;

import module11.actions.ActionKeywords;
import module11.utilities.BaseClass;
import module11.utilities.ExcelReading;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Sheet;


public class TC extends BaseClass {

	public static void main(String[] args) throws Exception {

		String path = ".\\src\\main\\java\\module11\\dataset\\MyDataEngine.xlsx";

		ExcelReading.setupExcel(path, "Sheet1");

		for (int i = 0; i < 5; i++) {
			String kw = (ExcelReading.getData(i, 1));

			if (kw.equalsIgnoreCase("openBrowser")) 
			{
				ActionKeywords.startBrowser();
			}
			else if (kw.equalsIgnoreCase("navigate")) 
			{
				ActionKeywords.navigate();
			} 
			else if (kw.equalsIgnoreCase("clickgmail")) 
			{
				ActionKeywords.clickGmailLink();
			}
			else if (kw.equalsIgnoreCase("quitBrowser")) 
			{
				ActionKeywords.quiting();
			}
		}
	}
}
