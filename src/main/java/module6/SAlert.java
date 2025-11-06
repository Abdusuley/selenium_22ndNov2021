package module6;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SAlert {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhre\\Documents\\GSync\\PCSync\\Selenium\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://seleniumautomationpractice.blogspot.com/2018/01/blog-post.html");
		
		//create the alert
		driver.findElement(By.id("alert")).click();
		
		//Initialize the Alert class and Switch the focus of WebDriver towards the alert
		Alert sa = driver.switchTo().alert();
		
		String actualText = sa.getText(); 
		
		System.out.println(actualText);
		
		boolean result = actualText.equals("Welcome to my Edureka");

		System.out.println(result);
		
		sa.accept();
		

	}

}
