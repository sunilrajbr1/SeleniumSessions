package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class S_35_BigBasketMultiMenuHandling {
    static WebDriver driver;
    public static void main(String[] args) throws InterruptedException {

        //Multi level menu handling with Actions class
            //Use case: level1 -> click on the menu. Example: click on Shop by Category
                        //level2 -> mouse hover. Example: Mouse hover on Beverages
                        //level3 => mouse hover. Example: Mouse hover on Tea
                        //level4 => click. Example: click on Green Tea.

        driver = new ChromeDriver();
        driver.get("https://www.bigbasket.com/");

        By level1 = By.xpath("(//span[text()='Shop by'])[2]");
        By level2 = By.linkText("Beverages");
        By level3 = By.linkText("Tea");
        By level4 = By.linkText("Green Tea");

        ParentChildMenu(level1, level2, level3, level4);
    }
    public static void ParentChildMenu(By level1, By level2, By level3, By level4) throws InterruptedException {
        getElement(level1).click();
        Thread.sleep(1000);
        Actions act = new Actions(driver);
        act.moveToElement(getElement(level2)).perform();
        Thread.sleep(1000);
        act.moveToElement(getElement(level3)).perform();
        Thread.sleep(1000);
        getElement(level4).click();
    }

    public static WebElement getElement(By locator){
        return driver.findElement(locator);
    }


}
