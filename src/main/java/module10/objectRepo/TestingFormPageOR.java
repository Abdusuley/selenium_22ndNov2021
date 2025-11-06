package module10.objectRepo;

import org.openqa.selenium.By;

import module10.utilities.BaseClass;

public class TestingFormPageOR extends BaseClass{

	public static By firstName = By.xpath("//input[@name='ts_first_name']");
	public static By lastName = By.xpath("//input[@id='ts_last_name']");
	public static By add = By.xpath("//textarea[@id='ts_address']");
	public static By nationality = By.xpath("//select[@id=\"ts_country\"]");
	public static By male = By.xpath("//*[@value='male']");
	public static By female = By.xpath("//*[@value='female']");
	public static By cricket = By.id("ts_checkbox1");
	public static By football = By.id("ts_checkbox2");
	public static By hockey = By.id("ts_checkbox3");
	public static By submit = By.name("Submit1");
	
	public static void formFill(String fName, String lName, String address) {
		
		enterTxt(firstName, fName);
		enterTxt(lastName, lName);
		enterTxt(add, address);
		select(nationality, 1);
		click(male);
		click(cricket);
		click(submit);
		alertAction("OK");
		
	}
	
}
