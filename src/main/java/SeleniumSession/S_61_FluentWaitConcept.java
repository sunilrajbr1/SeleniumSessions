package SeleniumSession;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class S_61_FluentWaitConcept {
    static WebDriver driver;
    public static void main(String[] args){
        //Wait(until();) --> FluentWait(C): until(){} + individual methods(){}
                            //--> WebDriverWait(C) : no methods

        //Best practice is used to create an object with lowest level WebDriverWait wait = new WebDriverWait
                // and it has no methods in it, only parent class methods. Not Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).
                // But, with Fluent wait also can use all the methods no problem with .object not like wait. in WebDriverWait.
        //Tomorrow, there is a new wait like (Sunil Wait) is implemented, then Sunil wait can extend FluentWait and implement its own methods.
                //Sunil Wait if it extends WebDriverWait what is the use, no use because it has no methods.

        driver = new ChromeDriver();
        driver.get("https://www.orangehrm.com/30-day-free-trial/");

        By firstName = By.id("Form_getForm_Name");
        //By firstName = By.id("Form_getForm_Name11"); //for custom exception

        //wait with fluent wait features:

//        Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
//                .withTimeout(Duration.ofSeconds(10))
//                .pollingEvery(Duration.ofSeconds(2))
//                .ignoring(NoSuchElementException.class)
//                .withMessage("========== element is not found" + firstName);
//        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys("test");

        //WebDriverWait with fluent wait features
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(ElementNotInteractableException.class)
                .withMessage("========== element is not found ==========" + firstName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys("test");

    }

    //WebDriverWait without Fluent Wait features
    public List<WebElement> waitForElementsVisible(By locator, int timeOut){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }
}
