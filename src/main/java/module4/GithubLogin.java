package module4;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GithubLogin {

	public static void main(String[] args) throws Exception {
		
		
		// Opening Browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhre\\Documents\\GSync\\PCSync\\Selenium\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
				
		//Open URL
		driver.get("https://github.com/");
		
		//Implement ImplicitlyWait
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		//Click on Login Button
		driver.findElement(By.xpath("//a[@href='/login']")).click();
		
		//Enter UserName
		driver.findElement(By.xpath("//input[@id='login_field' and @name = 'login']")).sendKeys("abhiseleniumdemo@gmail.com");
				
		//Enter password
		driver.findElement(By.xpath("//input[@id='password' and @name = 'password']")).sendKeys("!Teach123");
		
		//Click on SignIn
		driver.findElement(By.xpath("//input[@data-signin-label='Sign in']")).click();
		
		//Click on Logout button menu to see the logout button
		driver.findElement(By.xpath("//summary[@aria-label='View profile and more']")).click();
		
		Thread.sleep(5000);
		
		//Click on logOut
		driver.findElement(By.xpath("//*[contains(text(), 'Sign out')]")).click();
			
		//Quit the browser
		driver.quit();

	}

}
