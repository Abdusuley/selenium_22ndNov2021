package module10.utilities;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class BaseClass_PageFactory {

	public WebDriver driver;
	
	public void openBrowser(String browserName) 
	{
		try {
			if(browserName.equalsIgnoreCase("chrome"))
			{
				// Open Browser
				System.setProperty("webdriver.chrome.driver",
						".\\lib\\chromedriver.exe");
				driver = new ChromeDriver();
			}
			if(browserName.equalsIgnoreCase("firefox"))
			{
				// Open Browser
				System.setProperty("webdriver.gecko.driver",
						".\\lib\\geckodriver.exe");
				driver = new FirefoxDriver();
			}
			
		} catch (WebDriverException e) {
			System.out.println(e.getMessage());
		}		
	}
	
	public void openAUT() {
		driver.get("https://seleniumautomationpractice.blogspot.com");
	}
	
	public void implicitWait(int waittime) {
		driver.manage().timeouts().implicitlyWait(waittime, TimeUnit.SECONDS);
	}
	
	public void enterText(WebElement elementname, String data) {
		try {
			elementname.clear();
			elementname.sendKeys(data);
			System.out.println("Entered the - " + data + " - into the textbox having locator:- " + elementname);
		} catch (Exception e) {
			System.out.println("Unable to Entered the value into the textbox having locator:-" + elementname);
		}
	}
	public void click(WebElement elementname) {
		try {
			elementname.click();
			System.out.println("Clicked on the element having locator:- " + elementname);
		} catch (Exception e) {
			System.out.println("Unable to click on the element having locator:- " + elementname);
		}
	}
		
	}

