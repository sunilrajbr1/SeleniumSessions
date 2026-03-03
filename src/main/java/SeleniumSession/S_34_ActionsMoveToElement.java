package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class S_34_ActionsMoveToElement {
    static WebDriver driver;
    public static void main(String[] args) throws InterruptedException {

        driver = new ChromeDriver();
        driver.get("https://www.spicejet.com/");

        //rough work
        By addons = By.xpath("//div[text()='Add-ons']");
        By visservices = By.xpath("//div[text()='Visa Services']");

        Actions act = new Actions(driver);
        act.moveToElement(driver.findElement(addons)).perform();
        Thread.sleep(1500);
        driver.findElement(visservices).click();

        //Generic method

        // ParentChildMenu("Add-ons", "Visa Services");
        //ParentChildMenu("SpiceClub", "Benefits");

        By parentMenu = By.xpath("//*[text()='Add-ons']");
        By childMenu = By.xpath("//*[text()='Visa Services']");

        ParentChildMenu(parentMenu, childMenu);

    }

    public static void ParentChildMenu(By parentMenu, By childMenu) throws InterruptedException {
        Actions act = new Actions(driver);
        act.moveToElement(getElement(parentMenu)).perform();
        Thread.sleep(3000);
        getElement(childMenu).click();

  }

    public static void ParentChildMenu(String parentMenu, String childMenu) throws InterruptedException {
        Actions act = new Actions(driver);
        act.moveToElement(getElement(By.xpath("//*[text()='"+parentMenu+"']"))).perform();
        Thread.sleep(3000);
        getElement(By.xpath("//*[text()='"+childMenu+"']")).click();
    }

    public static WebElement getElement(By locator){
        return driver.findElement(locator);
    }
}
