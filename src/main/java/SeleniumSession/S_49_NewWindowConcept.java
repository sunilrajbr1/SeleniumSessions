package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_49_NewWindowConcept {
    //Use case: from the parent window, you have to open a new blank tab and then enter any url and enter:
    //New feature in Selenium 4:
        //driver.switchTo().newWindow(WindowType.TAB);
        //driver.switchTo().newWindow(WindowType.WINDOW)
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://orangehrm.com/30-day-free-trial/");
        String parentWindowId = driver.getWindowHandle();
        driver.switchTo().newWindow(WindowType.TAB); //it will open a blank tab and driver will switch to blank tab to it as well.
        //driver.switchTo().newWindow(WindowType.WINDOW); //it will open a blank Window and driver will switch to blank tab to it as well.
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/register");
        driver.close();
        driver.switchTo().window(parentWindowId);
        System.out.println("parent title: " + driver.getTitle());

    }
}
