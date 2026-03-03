package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class S_03_CrossBrowser {
    public static void main(String[] args){

        String browser = "chrome";
        //String browser = "opera"; //if incorrect browser then throws custom exception
        WebDriver driver = null;
        switch (browser.trim().toLowerCase()){
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            case "safari":
                driver = new SafariDriver();
                break;
            default:
                System.out.println("Please pass the right browser");
                //using own custom exceptiong created in BrowserException if passing wrong browser. Example: opera
                throw new S_04_BrowserException("=======Invalid Browser========");

                //break; //not using break here because we are using throw custom exception.
        }
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        driver.quit();



    }


}
