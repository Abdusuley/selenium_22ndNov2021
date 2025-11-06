package module7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframe {

	public static void main(String[] args) throws Exception {

		// Open Chrome Browser
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\abhre\\Documents\\GSync\\PCSync\\Selenium\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://seleniumautomationpractice.blogspot.com/2019/07/example-of-html-iframe-alternative.html");

		//Switch to frame 1
		driver.switchTo().frame("ID_Frame1");
		driver.findElement(By.name("ts_address")).sendKeys("Pune");
		
		//Switch to parentframe
		driver.switchTo().parentFrame();
		
		//Switch to frame 2
		driver.switchTo().frame("ID_Frame2");
		
		driver.findElement(By.name("firstname")).sendKeys("Abhresh");
		
	}

}
