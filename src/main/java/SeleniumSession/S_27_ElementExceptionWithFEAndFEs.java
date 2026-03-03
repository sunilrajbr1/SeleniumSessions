package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class S_27_ElementExceptionWithFEAndFEs {
    static WebDriver driver;

    public static void main(String[] args) {
        // Interview Question: Exception behaviour for FindElement and FindElements methods
        // driver.findElement(logo).click(); //NoSuchElementException: no such element: Unable to locate element
        //List<WebElement> logos = driver.findElements(logo); //empty list

        driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

        By logo = By.className("imp-responsive11");
        driver.findElement(logo).click(); //NoSuchElementException: no such element: Unable to locate element

        List<WebElement> logos = driver.findElements(logo); //empty list
        System.out.println(logos.size());  //0

    }
}
