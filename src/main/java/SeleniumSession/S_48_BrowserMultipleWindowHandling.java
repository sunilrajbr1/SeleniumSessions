package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.Iterator;
import java.util.Set;

public class S_48_BrowserMultipleWindowHandling {
    //Usecase: getWindowHandle() and getWindowHandles()
        //Open multiple windows and close but parent window should not be closed.
    public static void main(String[] args) throws InterruptedException {


    WebDriver driver = new ChromeDriver();
        driver.get("https://orangehrm.com/30-day-free-trial/"); // parent window
        String parentwindowId = driver.getWindowHandle();

    WebElement newsArticles = driver.findElement(By.xpath("//footer//a[contains(text(),'News Articles')]"));
    WebElement pressReleases = driver.findElement(By.xpath("//footer//a[contains(text(),'Press Releases')]"));
    //WebElement careers = driver.findElement(By.xpath("//footer//a[contains(text(),'Careers')]"));
    WebElement advancedOverview = driver.findElement(By.xpath("//footer//a[contains(text(),'Advanced Overview')]"));



    Actions act = new Actions(driver);
    act.click(newsArticles).perform();
    act.click(pressReleases).perform();
    //act.click(careers).perform();
    act.click(advancedOverview).perform();

    //1. fetch the window ids:
    Set<String> handles = driver.getWindowHandles();
    Iterator<String> it = handles.iterator();
    while(it.hasNext()){
        String windowId = it.next();
        driver.switchTo().window(windowId);
        System.out.println(driver.getTitle());
        if(!windowId.equals(parentwindowId)) {
            driver.close();
        }
        Thread.sleep(1500);
    }
    driver.switchTo().window(parentwindowId);
        System.out.println("Parent window ID : " + parentwindowId);

}

}
