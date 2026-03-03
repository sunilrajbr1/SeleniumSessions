package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_16_SendKeysWithCharSequence {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

        String name = "Naveen ";
        StringBuilder sb = new StringBuilder("Automation ");
        StringBuffer sf = new StringBuffer("Labs");

        //CharSequence
            //String
            //StringBuilder
            //StringBuffer
        driver.findElement(By.id("input-email")).sendKeys(name, sb, sf);

        String hostName = "www.naveen.com";
        String port = "8080";
        String param = "/index.html";
        driver.findElement(By.id("input-email")).sendKeys(hostName, port, param);

    }

}
