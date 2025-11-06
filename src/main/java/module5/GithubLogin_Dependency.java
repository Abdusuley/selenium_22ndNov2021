package module5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GithubLogin_Dependency {

	WebDriver driver;
	
	@Test(priority = 1)
	public void browser() {
		// Open Browser - BeforeSuite
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\abhre\\Documents\\GSync\\PCSync\\Selenium\\drivers\\chromedriver.exe");
		driver = new ChromeDriver();

	}

	@Test(priority = 1)
	public void Aut() {
		// open URL - BeforeTest
		driver.get("https://github.com/");
		//driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	}

	@Test(priority = 2)
	public void reachLoginPage() throws Exception {
		// Click to reach Login Page - BeforeClass
		driver.findElement(By.xpath("//a[@href='/log']")).click();

	}

	@Test(priority = 3, dependsOnMethods = "reachLoginPage")
	public void Login() throws Exception {
		// Login - @Test
		driver.findElement(By.xpath("//input[@id='login_field']")).sendKeys("abhiseleniumdemo@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("!Teach123");
		driver.findElement(By.xpath("//input[@name='commit']")).click();
		Thread.sleep(3000);
	}

	@Test(priority = 4)
	public void logOut() throws Exception {
		// Logout - AfterTest/AfterClass
		driver.findElement(By.xpath("//*[@aria-label='View profile and more']")).click();

		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@aria-label='View profile and more']//following::button[16]")).click();
	}

	@Test(priority = 5)
	public void quit() {
		// Quit - AfterSuite
		driver.quit();
	}
}
