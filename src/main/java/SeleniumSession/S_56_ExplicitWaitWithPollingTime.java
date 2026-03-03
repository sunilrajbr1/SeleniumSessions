package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class S_56_ExplicitWaitWithPollingTime {
    static WebDriver driver;
    public static void main(String[] args){
        driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

        By emailId = By.id("input-email");
        //second constructor
        //It checks every 2 seconds in 10 seconds and perform the action if the element is visible in 2 seconds or 4 seconds etc., for 10 seconds.
            //If it doesn't find the element after 10 seconds then NoSuchElementException
            //So, 10 seconds / 2 seconds = 5 times pollingtime or interval of time will check if the element is visible or not.
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10), Duration.ofSeconds(2)); //second constructor
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); //if you dont give polling time, then every 5 seconds (500 milli seconds), it will check by default.
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailId)).sendKeys("test9890@test.com");

        By terms = By.linkText("Terms & Conditions");

        S_11_ElementUtil eleUtil = new S_11_ElementUtil(driver);
        eleUtil.waitForElementAndClick(terms, 10);


    }
}
