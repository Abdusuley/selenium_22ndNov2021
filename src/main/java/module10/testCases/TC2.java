package module10.testCases;

import org.testng.annotations.Test;

import module10.objectRepo.HomePageOR;
import module10.objectRepo.TestingFormPageOR;
import module10.utilities.BaseClass;

public class TC2 extends BaseClass {

	@Test
	public void systemSetup() {
		
		openBrowser("chrome");
		openAUT();
		HomePageOR hor = new HomePageOR();
		hor.clickShortWait();
		TestingFormPageOR tfpor = new TestingFormPageOR();
		tfpor.formFill("Abhresh", "Sugandhi", "Pune, Maharashtra");
		
	}
	
	
}
