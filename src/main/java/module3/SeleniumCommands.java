package module3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumCommands {

	public static void main(String[] args) {
		
		//Start Browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Documents\\Automation\\edureka_22ndNov2021\\lib\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		
		//Kill Browser
//		driver.close();//Closes the current active window during this instance
//		driver.quit();//Kill the browser driver which will actually close all the windows opened during the current instanct
		
		//Get on the browser
		driver.get("https://www.udemy.com");// open the AUT on the browser
		
		
		//Element Handling commands
		//Call Browser - Locate the element - Act on it
		driver.findElement(By.id("")).click(); // to click on element
		driver.findElement(By.id("")).sendKeys("Abhresh"); // enter text into the text box
		driver.findElement(By.id("")).clear();// erase the text from the text box

	}

}
