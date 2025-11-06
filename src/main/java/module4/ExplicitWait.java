package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class ExplicitWait {
    public static WebDriver driver;
    public static  WebDriverWait wait;

	public static void main(String[] args) {

		// Opening Browser
		WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Open the URL
		driver.get("https://seleniumautomationpractice.blogspot.com/2021/05/blog-post.html");
				
		//ExplicitWait for exclusive situation
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='mybutton']"))).click();
		
		String pageTitle = driver.getTitle();
	       System.out.println(pageTitle);
//	       if (pageTitle.contains("Long Wait")) {
//	    	   
//	    	   System.out.println("Login Successful");
//	       } else {
//	    	   System.out.println("Failed to Log in");
//	       }

		
		
	}

}
