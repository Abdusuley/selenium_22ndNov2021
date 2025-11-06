package module6;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CAlert {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\abhre\\Documents\\GSync\\PCSync\\Selenium\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("https://seleniumautomationpractice.blogspot.com/2018/01/blog-post.html");

		// create the alert
		driver.findElement(By.id("confirm")).click();

		// Initialize the Alert class and Switch the focus of WebDriver towards the
		// alert
		Alert ca = driver.switchTo().alert();

		String actualText = ca.getText();

		System.out.println(actualText);

		boolean result = actualText.equals("Do you want to continue?");

		Thread.sleep(5000);
		
		System.out.println(result);
		
		ca.dismiss();

	}

}
