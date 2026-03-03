package SeleniumSession;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class S_59_WaitForAlert {
    static WebDriver driver;
    //alertIsPresent() method it automatically switches from browser to JS alert popup and performs the action here.
        //you dont have to specifically mention manually to switch to JS alert popup
    public static void main(String[] args){
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        System.out.println(alert.getText());
        alert.accept();
    }
    public static Alert waitForAlertAndSwitch(int timeOut){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
        return wait.until(ExpectedConditions.alertIsPresent());
    }
    public static String getAlertText(int timeOut){
        return waitForAlertAndSwitch(timeOut).getText();
    }
    public static void acceptAlert(int timeOut){
        waitForAlertAndSwitch(timeOut).accept();
    }
    public static void dismissAlert(int timeOut){
        waitForAlertAndSwitch(timeOut).dismiss();
    }
    public static void enterValueOnAlert(int timeOut, String value){
        waitForAlertAndSwitch(timeOut).sendKeys(value);
    }




}
