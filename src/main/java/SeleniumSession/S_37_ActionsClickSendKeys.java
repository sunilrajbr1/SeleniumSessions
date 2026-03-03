package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class S_37_ActionsClickSendKeys {
    static WebDriver driver;
    public static void main(String[] args) throws InterruptedException {

        //Difference between Webelement Sendkeys and Actions Sendkeys
                            //Webelement click and Actions click methods

        //Webelement Sendkeys : sendkeys.
        //Actions class sendkeys: move -> click -> send keys
        //          (it is like user performing action, moving the cursor to the input box then click and enters the text)

        //Webelement click : click.
        //Actions class click: move -> click
                        //(it is like user performing action, moving the cursor to the button at the center then click.

        //When to use weblement click and action click.
            //Example: if checkbox and button are overlapped then webelment click might not be useful, gives element not interactable exception.
                        //if Actions class click is used, then it will move internally to the particular element example button and then click on it.
        //if both webelement and actions click is not working then we have to use JavaScriptExecutor click()

        driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/register");
        Actions act = new Actions(driver);
        act.sendKeys(driver.findElement(By.id("input-firstname")), "sunil").perform();
        act.click(driver.findElement(By.name("agree"))).perform();

    }

    public void doActionsSendKeys(By locator, String value){
        Actions act = new Actions(driver);
        act.sendKeys(getElement(locator), value).perform();
    }
    public void doActionsClick(By locator){
        Actions act = new Actions(driver);
        act.sendKeys(getElement(locator)).perform();
    }
    public static WebElement getElement(By locator){
        return driver.findElement(locator);
    }
}
