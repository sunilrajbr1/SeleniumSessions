package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.Iterator;
import java.util.Set;

public class S_47_BrowserWindowHandlingConcept {
    //Use case: getWindowHandles(). Open two windows and close.
    //We have switch the driver from parent window to child window and viceversa
        // 1. before switching capture the parent window id with driver.getWindowHandles and store in Set of a string. Ex: Set<String> handles = driver.getWindowHandles();
            //and store that set of string values to iterator Ex: Iterator<String> it = handles.iterator();
            // move it to next to capture the parent window id. Ex: String parentWindowId = it.next();
            // move it to again next to capture the child window id. Ex:String childWindowId = it.next();
        // 2. now switching.
            // switch the driver from parent to child window. Ex: driver.switchTo().window(childWindowId);
            // capture the title of the child window Ex: System.out.println("child window title: " + driver.getTitle());
            // driver.close(). Close the child window
            // switch the driver from child to parent window now. Ex:  driver.switchTo().window(parentWindowId);
            // capture the title of the parent window Ex: System.out.println("parent window title: " + driver.getTitle());
            // driver.quit(). quit the parent window


    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://orangehrm.com/30-day-free-trial/"); // parent window
        //if in the dom any link having attribute and the value target="_blank" then it will open in the new window or tab

        WebElement newsArticles = driver.findElement(By.xpath("//footer//a[contains(text(),'News Articles')]"));
        //newsArticles.click(); // child window //ElementClickInterceptedException When normal click is not working
        // then you will get ElementClickInterceptedException. So, you have to use Actions class click() method and perform() method in that case.

        Actions act = new Actions(driver);
        act.click(newsArticles).perform();

        //1. fetch the window ids for parent and child windows
        Set<String> handles = driver.getWindowHandles();
        //iterator will help you to fetch the values for those who are not maintaining the orders
        Iterator<String> it = handles.iterator();

        String parentWindowId = it.next();
        System.out.println("Parent Window ID: " + parentWindowId);

        String childWindowId = it.next();
        System.out.println("Child Window ID: " + childWindowId);

        //2. Switch work
        driver.switchTo().window(childWindowId);
        System.out.println("child window title: " + driver.getTitle());
        driver.close(); //close() will close the browser.
                        // now driver is lost after driver.close() and now you have switch back
                        // the driver from child to parent.

        driver.switchTo().window(parentWindowId); //back to parent window
        System.out.println("parent window title: " + driver.getTitle());
        driver.quit(); // quit the parent window.



    }
}
