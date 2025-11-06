package module10.objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import module10.utilities.BaseClass_PageFactory;

public class HomePageOR_PF extends BaseClass_PageFactory{

	public HomePageOR_PF(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[contains(text(), 'Testing Form Page')]")
	WebElement testingFormPage;

	public void clickTestingFormPage() {
		
		click(testingFormPage);
		
	}
	
}
