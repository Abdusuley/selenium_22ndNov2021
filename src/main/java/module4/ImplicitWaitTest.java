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
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ImplicitWaitTest {

    public static WebDriver driver;

    public static void main(String[] args) {
        try {
            initDriver();
            loginToGmail();
            takeScreenshot();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            tearDown();
        }
    }

    public static void initDriver() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public static void loginToGmail() {
        driver.get("https://accounts.google.com/signin");

        WebElement email = driver.findElement(By.id("identifierId"));
        email.sendKeys("seleniumwebtraining@gmail.com");
        driver.findElement(By.id("identifierNext")).click();
        driver.findElement(By.name("Passwd")).sendKeys("SPractice456");
        driver.findElement(By.id("passwordNext")).click();
      //Validate test by getting the page title
        String pageTitle = driver.getTitle();
//        System.out.println(pageTitle);
        if (pageTitle.contains("Inbox")) {
     	   
     	   System.out.println("Login Successful");
        } else {
     	   System.out.println("Failed to Log in");
        }

        // Explicit wait for password field to be visible
		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * WebElement password =
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("Passwd")));
		 * password.sendKeys("SPractice456");
		 * driver.findElement(By.id("passwordNext")).click();
		 */
    }

    public static void takeScreenshot() throws IOException {
        TakesScreenshot scrShot = ((TakesScreenshot) driver);
        File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcFile, new File("target/screenshots/" + System.currentTimeMillis() + ".png"));
    }

    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}


