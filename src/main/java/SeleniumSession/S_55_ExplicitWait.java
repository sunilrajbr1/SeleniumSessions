package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class S_55_ExplicitWait {
    static WebDriver driver;
    public static void main(String[] args) {
        //Explicit Wait: Applying wait explicitly at certain condition
        //Two Types of Explicit Wait:
        //WebDriverWait
        //FluentWait

        //Wait(I) until(); ---implements---> FluentWait(C) until(){} + individual methods(){} ---extends---> WebDriverWait(C) - no methods.

            //Wait is a interface and has it's until() abstract method (method having no body, non implemented).
                //FluentWait is class uses implements keyword to inherit the overriden method until(){} method from Wait interface.
                //FluentWait is the parent class gives implementation to until() method (overriden method from Wait interface and it
                //has its own methods.
                //WebDriverWait is child class of FluentWait class (parent class). WebDriverDriver wait has no methods extending parent class

        driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

        By emailId = By.id("input-email");
        By password = By.id("input-password");
        By loginBtn = By.xpath("//input[@value='Login']");

        //So, we are applying explicit wait for only username field to send the values and it makes sense to apply
            //only of username because once the login page loads, we can check for one field may be username field if it exists,
            //then password field also been seen, and Login button will also been seen, no need to apply explicit wait from password field and login button.
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        WebElement email_ele = wait.until(ExpectedConditions.presenceOfElementLocated(emailId));
//        email_ele.sendKeys("test9890@test.com");
//
//        driver.findElement(password).sendKeys("test@12345");
//        driver.findElement(loginBtn).click();

        //Generic method
        waitForElementPresence(emailId, 10).sendKeys("test9890@test.com");
        getElement(password).sendKeys("test@12345");
        getElement(loginBtn).click();
    }

    /**
     * An expectation for checking that an element is present on the DOM of a page.
     * This does not necessarily mean that the element is visbile
     * @param locator
     * @param timeOut
     * @return
     */
    public static WebElement waitForElementPresence(By locator, int timeOut){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * An expectation for checking that an element is present in the DOM of a page and visible
     * Visbility means that the element is not only displayed but also has a height and width is greater than 0.
     * @param locator
     * @param timeOut
     * @return
     */

    public static WebElement waitForElementVisible(By locator, int timeOut){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement getElement(By locator){
        return driver.findElement(locator);
    }

}
