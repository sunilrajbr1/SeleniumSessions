package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class S_60_WaitForWindowTab {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://orangehrm.com/30-day-free-trial/"); // parent window
        WebElement newsArticles = driver.findElement(By.xpath("//footer//a[contains(text(),'News Articles')]"));
        Actions act = new Actions(driver);
        act.click(newsArticles).perform(); //child window

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean flag = wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        System.out.println(flag);
    }
    }
