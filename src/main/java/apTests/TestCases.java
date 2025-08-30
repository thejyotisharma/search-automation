
package apTests;

import java.util.List;
import java.util.concurrent.TimeUnit;

import jdk.nashorn.internal.runtime.ECMAException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
//Selenium Imports
import java.util.logging.Level;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
///

public class TestCases {
    WebDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();
    }

    public void testCase01() throws Exception {
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.amazon.in/");
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("amazon")) {
            System.out.println("end Test case: testCase01 : Pass");
        } else {
            throw new Exception("amazon not in url");
        }
    }


    public void testCase02() throws Exception {
        System.out.println("Start Test case: testCase02");
       WebElement element =  driver.findElement(By.id("twotabsearchtextbox"));
       element.sendKeys("laptop");
//        driver.findElement(By.id("nav-search-submit-button")).click();
//        WebElement result = driver.findElement(By.cssSelector(".s-result-item h2 span"));
//      String Result = result.getText();
//        if (Result.contains("laptop")) {
//            System.out.println("end Test case: testCase02 : Pass");
//        } else {
//            throw new Exception("result not found");
//        }
        element.sendKeys(Keys.ENTER);
        List<WebElement> searchResults = driver.findElements(By.cssSelector(".s-result-item h2 span"));
        for(WebElement element1 : searchResults){
           String text = element1.getText();
          if(text.contains("laptop")){
              System.out.println("end Test Case : PASS");
              break;
            }
        }

    }
    public void testCase03() throws Exception{
        //Step 1: Click on a category from the navigation menu (e.g., "Electronics")
        //Step 2: Make sure that the resulting page corresponds to the clicked category (e.g., the page url includes "electronics")
      WebElement element = driver.findElement(By.xpath("//*[@id=\"nav-xshop\"]/a[9]"));
      element.click();
      String url = driver.getCurrentUrl();
      if(url.contains("electronics")){
          System.out.println("TestCase03 : PASSED");
      } else{
          System.out.println("TestCase03 : FAILED");
        }

    }


}



