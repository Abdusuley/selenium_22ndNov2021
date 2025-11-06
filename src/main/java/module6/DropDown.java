package module6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\abhre\\Documents\\GSync\\PCSync\\Selenium\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://seleniumautomationpractice.blogspot.com/2017/10/functionisogramigoogleanalyticsobjectri.html");

		// Initialize the Select class and switch the focus of webdriver from the whole page to that specific element where you want to interact
		Select s = new Select(driver.findElement(By.xpath("//select[@id=\"continents\"]")));
		
		// Select Africa using Index position
		s.selectByIndex(2);
		
		// Select South America by visible text
		s.selectByVisibleText("South America");
		
		// Select Antartica by Value
		s.selectByValue("g");
		
	}

}
