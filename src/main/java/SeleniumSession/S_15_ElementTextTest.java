package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import javax.swing.text.Element;

public class S_15_ElementTextTest {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

        By header = By.tagName("h2");
        By forgotText = By.linkText("Forgotten Password");
        By footerHeader = By.tagName("h5");

        S_11_ElementUtil eleUtil = new S_11_ElementUtil(driver);
        String m1 = eleUtil.doGetElementText(header);
        String m2 = eleUtil.doGetElementText(forgotText);
        String m3 = eleUtil.doGetElementText(footerHeader);

        System.out.println(m1);
        System.out.println(m2);
        System.out.println(m3);

    }
}
