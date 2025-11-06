package module6;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PAlert {

	public static void main(String[] args) throws Exception {
	
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\abhre\\Documents\\GSync\\PCSync\\Selenium\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("https://seleniumautomationpractice.blogspot.com/2018/01/blog-post.html");

		// create the alert
		driver.findElement(By.id("prompt")).click();

		// Initialize the Alert class and Switch the focus of WebDriver towards the
		// alert
		Alert pa = driver.switchTo().alert();

		String actualText = pa.getText();

		System.out.println(actualText);

		boolean result = actualText.equals("Do you want to continue?");
		
		System.out.println(result);
		
		pa.sendKeys("Abhresh Sugandhi");
		
		pa.accept();

	}

}
