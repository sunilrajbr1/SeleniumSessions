package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class S_39_ActionsSendKeysWithPause {
    static WebDriver driver;
    public static void main(String[] args){
        driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/register");

        By firstName = By.id("input-firstname");
//        WebElement firstNameEle = driver.findElement(firstName);

//        Actions act = new Actions(driver);
//        String myName = "Sunil kumar";
//
//        char ch[] = myName.toCharArray();
//        for(char c : ch){
//            act.sendKeys(firstNameEle, String.valueOf(c)).pause(500).perform();
//        }
        doActionsSendKeysWithPause(firstName, "sunil kumar", 500);
    }

    public static void doActionsSendKeysWithPause(By locator, String value, long pauseTime) {
        Actions act = new Actions(driver);
        String myName = "Sunil kumar";
        char ch[] = myName.toCharArray();
        for (char c : ch) {
            act.sendKeys(getElement(locator), String.valueOf(c)).pause(pauseTime).perform();

        }
    }

    public static WebElement getElement(By locator){
        return driver.findElement(locator);
    }
}
