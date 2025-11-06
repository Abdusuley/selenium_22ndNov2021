package module10.testCases;

import module10.objectRepo.HomePageOR;
import module10.objectRepo.TestingFormPageOR;
import module10.utilities.BaseClass;

public class TC1 extends BaseClass{

	public static void main(String[] args) {
	
		openBrowser("Chrome");
		openAUT();

		HomePageOR hor = new HomePageOR();
		hor.clickTestingFormPage();
		
		TestingFormPageOR tfpor = new TestingFormPageOR();
		tfpor.formFill("Abhresh", "Sugandhi", "Pune, Maharashtra");
		
	}
}
