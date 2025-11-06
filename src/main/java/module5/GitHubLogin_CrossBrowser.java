package module5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class GitHubLogin_CrossBrowser {

	WebDriver driver;

	// OpenBrowser - BeforeSuite
	@Parameters("browser")
	@Test(priority = 0)
	public void browserSetup(String browserName) {
		
		if(browserName.equalsIgnoreCase("Chrome")) 
		{
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Documents\\Automation\\edureka_22ndNov2021\\lib\\chromedriver.exe");
			driver = new ChromeDriver();
		}
		else if (browserName.equalsIgnoreCase("Firefox"))
		{
			System.setProperty("webdriver.gecko.driver", "C:\\Users\\USER\\Documents\\Automation\\edureka_22ndNov2021\\lib\\geckodriver.exe");
			driver = new FirefoxDriver();
		}
		else if (browserName.equalsIgnoreCase("IE"))
		{
			System.setProperty("webdriver.ie.driver", "C:\\Users\\abhre\\Documents\\GSync\\PCSync\\Selenium\\drivers\\iedriverserver.exe");
			driver = new InternetExplorerDriver();
		}
		else {
			System.out.println("Invalid Browser Name");
		}	
	}

	// OpenURL - Before Test
	@Test(priority = 1)
	public void openURL() {
		driver.get("http://github.com");
	}

	// Click SignIn Button - Before Class
	@Test(priority = 2)
	public void clickSignIn() throws Exception {
		driver.findElement(By.xpath("//*[@href='/login']")).click();
		Thread.sleep(3000);
	}

	// LogIn - @Test
	@Parameters({"UserNameValue", "PasswordValue"})
	@Test(priority = 3, dependsOnMethods = "clickSignIn")
	public void logIn(String Uname, String pass) throws Exception {
		// Enter user Name
		driver.findElement(By.id("login_field")).sendKeys(Uname);

		// Enter password
		driver.findElement(By.id("password")).sendKeys(pass);

		// Click on Login button
		driver.findElement(By.name("commit")).click();

		Thread.sleep(3000);

	}

	// LogOut - After Class
	@Test(priority = 4, dependsOnMethods = "logIn")
	public void logOut() throws Exception {
		// Click the button to open the signout element
		driver.findElement(By.xpath("//*[@aria-label='View profile and more' and @aria-haspopup='menu']")).click();

		Thread.sleep(3000);

		// Click on Sign Out button
		driver.findElement(
				By.xpath("//*[@aria-label='View profile and more' and @aria-haspopup='menu']//following::button[15]"))
				.click();
	}

	// QuitBrowser - After Suite
	@Test(priority = 5)
	public void browserQuiting() {
		driver.quit();
	}

}
