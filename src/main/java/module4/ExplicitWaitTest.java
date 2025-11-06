package module4;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExplicitWaitTest {
	private static WebDriver driver; 
	private WebDriverWait wait;
	
	@Test
	public void loginToGmail() {
	    WebDriverManager.edgedriver().setup();
	    driver = new EdgeDriver();

	    driver.manage().window().maximize();
	    driver.manage().deleteAllCookies();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    driver.get("https://accounts.google.com/signin");

	    // Login steps
	    WebElement emailField = driver.findElement(By.id("identifierId"));
	    emailField.sendKeys("seleniumwebtraining@gmail.com");
	    driver.findElement(By.id("identifierNext")).click();

	    WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("Passwd")));
	    passwordField.sendKeys("SPractice456");
	    driver.findElement(By.id("passwordNext")).click();

	    wait.until(ExpectedConditions.titleContains("Google Account"));

	    // Click Google Apps icon
	    WebElement googleAppsIcon = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[aria-label='Google apps']")));
	    googleAppsIcon.click();
	    googleAppsIcon.click();

	    // Switch to iframe
	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe[role='presentation']")));

	    // Store current window handle
	    String originalWindow = driver.getWindowHandle();

	    // Click on Gmail icon
	    WebElement gmailApp = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Gmail']/ancestor::a")));
	    gmailApp.click();

	    // Switch back to default content
	    driver.switchTo().defaultContent();

	    // Wait for the new tab to appear
	    wait.until(driver -> driver.getWindowHandles().size() > 1);

	    // Switch to the new tab
	    for (String windowHandle : driver.getWindowHandles()) {
	        if (!windowHandle.equals(originalWindow)) {
	            driver.switchTo().window(windowHandle);
	            break;
	        }
	    }

	    // Wait for Gmail to load
	    wait.until(ExpectedConditions.titleContains("Gmail"));

	    String pageTitle = driver.getTitle();
	    System.out.println(pageTitle);
	    if (pageTitle.contains("Gmail")) {
	        System.out.println("Successfully navigated to Gmail.");
	    } else {
	        System.out.println("Failed to navigate to Gmail.");
	    }
	}
	
	public static void takeScreenshot() throws IOException {
        TakesScreenshot scrShot = ((TakesScreenshot) driver);
        File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcFile, new File("target/screenshots/" + System.currentTimeMillis() + ".png"));
    }
    
	@AfterClass
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }


	
}
