package module10.objectRepo;

import org.openqa.selenium.By;

import module10.utilities.BaseClass;

public class HomePageOR extends BaseClass {

	public static By testingFormPage = By.xpath("//a[contains(text(), 'Testing Form Page')]");
	public static By shortWait = By.xpath("//a[contains(text(), 'Short Wait')]");
	
	
	public static void clickTestingFormPage() {
		
	click(testingFormPage);
		
	}
	
	public static void clickShortWait() {
		
		click(shortWait);
	}
}
