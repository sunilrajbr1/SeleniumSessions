package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_13_ElementClick {
    static WebDriver driver;
    public static void main(String[] args){
        //click: button, link, checkbox, radiobutton, image
        driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

        //Only links will have html <a> tag and text in html dom
        driver.findElement(By.linkText("Login")).click();

        By loginLink = By.linkText("Login");
        By registerLink = By.linkText("Register");
        By agreeCheckBox = By.name("agree");

        doClick(loginLink);
        doClick(registerLink);
        doClick(agreeCheckBox);
    }
    public static WebElement getElement(By locator){
        return driver.findElement(locator);
    }
    public static void doClick(By locator){
        getElement(locator).click();
    }
}
