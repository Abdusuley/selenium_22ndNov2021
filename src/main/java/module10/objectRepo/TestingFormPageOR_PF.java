package module10.objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import module10.utilities.BaseClass_PageFactory;

public class TestingFormPageOR_PF extends BaseClass_PageFactory {

	public TestingFormPageOR_PF(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@name='ts_first_name']")
	WebElement fName;
	
	@FindBy(xpath = "//input[@id='ts_last_name']")
	WebElement lName;
	
	@FindBy(xpath = "//textarea[@id='ts_address']")
	WebElement add;
	
	public void formFill(String fname, String lname, String address) {
		
		enterText(fName, fname);
		enterText(lName, lname);
		enterText(add, address);
		
	}
}




