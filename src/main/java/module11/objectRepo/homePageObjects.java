package module11.objectRepo;

import org.openqa.selenium.By;

import module11.utilities.BaseClass;

public class homePageObjects extends BaseClass{

	public static By gmail = By.linkText("Gmail");
	
	public static void ClickGmail() {
		click(gmail);
	}
	


}

