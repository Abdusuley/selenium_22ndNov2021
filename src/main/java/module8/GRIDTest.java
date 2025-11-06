package module8;

import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;

public class GRIDTest {

    private WebDriver driver;

    @Parameters("device") // <-- must match testng.xml param name
    @Test(priority = 0)
    public void Nodes(String device) throws Exception {

        MutableCapabilities options;

        if ("Node1".equalsIgnoreCase(device)) {
            ChromeOptions chrome = new ChromeOptions();
            // set any Chrome args/caps here, e.g. chrome.addArguments("--headless=new");
            options = chrome;
            driver = new RemoteWebDriver(new URL("http://192.168.2.3:5858"), options); // /wd/hub not needed in Selenium 4
        } else if ("Node2".equalsIgnoreCase(device)) {
            FirefoxOptions firefox = new FirefoxOptions();
            // set any Firefox args/caps here
            options = firefox;
            driver = new RemoteWebDriver(new URL("http://192.168.2.3:6868"), options);
        } else {
            throw new IllegalArgumentException("Unknown device parameter: " + device);
        }
    }

    @Test(priority = 1, dependsOnMethods = "Nodes")
    public void OpenAUT() {
        driver.get("https://www.selenium.dev/");
    }

    @Test(priority = 2, dependsOnMethods = "OpenAUT")
    public void Validate() {
        String actualHeading = driver.findElement(By.tagName("h1")).getText();
        System.out.println(actualHeading);

        String expectedHeading = "Selenium automates browsers. That's it!";
        boolean headingMatchResults = actualHeading.equals(expectedHeading);
        System.out.println("Heading Match Results are: " + headingMatchResults);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
