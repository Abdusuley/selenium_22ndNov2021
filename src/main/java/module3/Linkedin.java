package module3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkedin {

	public static void main(String[] args) {
		
		//Open the Browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\USER\\Documents\\Automation\\edureka_22ndNov2021\\lib\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		// Get the URL of the AUT
		driver.get("https://www.linkedin.com/login");
		
		// Type into the User Name
		driver.findElement(By.id("username")).sendKeys("Abdul");
		
		driver.findElement(By.name("session_password")).sendKeys("Lagbaja");
		
		//Show password
		driver.findElement(By.className("button__password-visibility")).click();
		
		driver.findElement(By.linkText("Forgot password?")).click();	
//		driver.findElement(By.xpath("//input[@id='username']")).clear();
		driver.findElement(By.cssSelector("input[id='username']")).clear();
}
}
