package module10.testCases;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import module10.objectRepo.HomePageOR;
import module10.objectRepo.TestingFormPageOR;
import module10.utilities.BaseClass;

public class TC3 extends BaseClass {

	Workbook wb;
	Sheet sh;
	int numrows;
	int numcols;
	
	@Test(priority = 0)
	public void systemSetup() {
		openBrowser("chrome");
		openAUT();		
	}
	
	@Test(priority = 1, dataProvider = "supplyData")
	public void formValidation(String fName, String lName, String address) {

		HomePageOR hor = new HomePageOR();
		hor.clickTestingFormPage();

		TestingFormPageOR tfpor = new TestingFormPageOR();
		tfpor.formFill(fName, lName, address);
		
	}

	@DataProvider
	public Object[][] supplyData() throws Exception{
		
		//File Location for Input data
		FileInputStream fis = new FileInputStream("C:\\Users\\USER\\Documents\\Automation\\edureka_22ndNov2021\\src\\main\\java\\module10\\dataSet\\testData.xlsx");
	
		//Open workbook
		wb = WorkbookFactory.create(fis);
		
		//Declare sheet name for reading
		sh = wb.getSheet("Sheet1");
		
		//Total no of Rows and columns where data is available
		numrows = sh.getLastRowNum()+1; //9+1=10
		
		numcols = sh.getRow(0).getLastCellNum();//2+1=3 
		
		//Declaring each dimension of the two dimensional objects
		Object[][] dataSet = new Object[numrows][numcols];
				
		for(int row=0; row<numrows; row++)
		{
			for(int col=0; col<numcols; col++)
			{
				dataSet[row][col] = sh.getRow(row).getCell(col).toString();
			}
			
		}
		return dataSet;

	}
	
	
}




