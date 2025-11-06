package module8;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriverException;


public class Tc1Test {
	WebDriver driver;

	@BeforeMethod
	// Open Chrome Browser
	public void browser(String browserName) {
		try {
			if (browserName.equalsIgnoreCase("Chrome")) {
				System.setProperty("webdriver.chrome.driver", ".\\lib\\chromedriver.exe");
				driver = new ChromeDriver();
				System.out.println(browserName + "browser is up and running");
			} else if (browserName.equalsIgnoreCase("firefox")) {
				System.setProperty("webdriver.gecko.driver", ".\\lib\\geckodriver.exe");
				driver = new FirefoxDriver();
				System.out.println(browserName + "browser is up and running");
			}
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		} catch (WebDriverException e) {
			System.out.println("Unable to launch" + browserName + "browser" + e.getMessage());
		}
	}

	@Test
	public void tc1() {
		driver.get("https://seleniumautomationpractice.blogspot.com/");
		
		driver.findElement(By.linkText("Testing Form Page")).click();
		driver.findElement(By.id("ts_first_name")).click();
		driver.findElement(By.id("ts_first_name")).sendKeys("Abhresh");
		driver.findElement(By.id("ts_last_name")).sendKeys("Sugandhi");
		driver.findElement(By.id("ts_address")).sendKeys("Pune, India");
		driver.findElement(By.name("ts_gender")).click();
		driver.findElement(By.id("ts_checkbox1")).click();
		driver.findElement(By.name("Submit1")).click();
	}
}
