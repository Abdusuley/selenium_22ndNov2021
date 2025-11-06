package module6;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class MultiSelect {

	public static void main(String[] args) throws Exception {

		// Open Chrome Browser
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\abhre\\Documents\\GSync\\PCSync\\Selenium\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		//open url
		driver.get("https://seleniumautomationpractice.blogspot.com/2017/10/functionisogramigoogleanalyticsobjectri.html");

		//Define a WebElement on which you want to perform the activities
		WebElement e = driver.findElement(By.xpath("//select[@name='selenium_commands']"));
		
		//Select the element using select class focus on the element for interactions
		Select s = new Select(e);
	
		//Part 1
		//Select and Deselect an option
		s.selectByIndex(2);
		Thread.sleep(5000);
		s.deselectByVisibleText("Switch Commands");
			
		//Part 2
		/*
		 * To run all the option in a loop one by one and also 
		 * print them into the console output 
		 * To get all the options Select all the option and deselect them in one go
		 */
		
		List<WebElement> eList = s.getOptions();
		
		int totalCount = eList.size();
		
		System.out.println(totalCount);
		
		for(int i=0; i<totalCount; i++)
		{
			
			String sValue = eList.get(i).getText();
			System.out.println(sValue);
			
			Thread.sleep(5000);
			
			s.selectByIndex(i);
			Thread.sleep(5000);
		}
		
				
	}
}








