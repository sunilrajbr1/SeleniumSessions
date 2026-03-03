package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.security.Key;

public class S_40_ActionsScrolling {
    static WebDriver driver;
        public static void main(String[] args) throws InterruptedException {
            driver = new ChromeDriver();
            driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/register");

            //partial scrolling
            Actions act = new Actions(driver);
//            act.sendKeys(Keys.PAGE_DOWN).perform();
//            Thread.sleep(2000);
//            act.sendKeys(Keys.PAGE_UP).perform();

//            //scroll to footer of the page
//            act.sendKeys(Keys.CONTROL).sendKeys(Keys.END).perform();
//            Thread.sleep(2000);
//
//            //scroll to top of the page
//            act.sendKeys(Keys.CONTROL).sendKeys(Keys.UP).perform();
//            Thread.sleep(2000);

            //scroll to element: //performing two actions here
            act.scrollToElement(driver.findElement(By.linkText("OpenCart")))
                    .click(driver.findElement(By.linkText("OpenCart"))).perform();
    }
}
