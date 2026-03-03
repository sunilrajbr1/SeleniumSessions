package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class S_12_LoginPageTest {
    public static void main(String[] args) {
        S_05_BrowserUtil brUtil = new S_05_BrowserUtil();
        WebDriver driver = brUtil.initDriver("chrome");
        brUtil.launchURL("https:naveenautomationlabs.com/opencart/index.php?route=account/login");
        System.out.println(brUtil.getPageTitle());

        By emailId = By.id("input-email");
        By password = By.id("input-password");
        S_11_ElementUtil eleUtil = new S_11_ElementUtil(driver);
        eleUtil.doSendKeys(emailId, "test@gmail.com");
        eleUtil.doSendKeys(password, "test@123");
        brUtil.quitBrowser();
    }
}
