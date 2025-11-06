package module5;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GithubLogin {

	// Opening Browser - BeforeSuite
	// Open URL - BeforeTest
	// Click on Login Button - BeforeClass
	// Login - @Test
	// Logout - AfterTest
	// Quit - AfterSuite

	WebDriver driver;
	
	@BeforeSuite
	public void openBrowser() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\abhre\\Documents\\GSync\\PCSync\\Selenium\\drivers\\chromedriver.exe");
		driver = new ChromeDriver();
	}

	@BeforeTest
	public void openAut() {
		driver.get("https://github.com/");

		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	}

	@BeforeClass
	public void clickLogin() {
		driver.findElement(By.xpath("//a[@href='/login']")).click();
	}

	@Test
	public void logIn() {

		// Enter UserName
		driver.findElement(By.xpath("//input[@id='login_field' and @name = 'login']")).sendKeys("abhiseleniumdemo@gmail.com");

		// Enter password
		driver.findElement(By.xpath("//input[@id='password' and @name = 'password']")).sendKeys("!Teach123");

		// Click on SignIn
		driver.findElement(By.xpath("//input[@data-signin-label='Sign in']")).click();

	}

	@AfterTest
	public void logOut() throws Exception {

		// Click on Logout button menu to see the logout button
		driver.findElement(By.xpath("//summary[@aria-label='View profile and more']")).click();

		Thread.sleep(5000);

		// Click on logOut
		driver.findElement(By.xpath("//*[contains(text(), 'Sign out')]")).click();

	}

	@AfterSuite
	public void Quit() {
		driver.quit();
	}
}
