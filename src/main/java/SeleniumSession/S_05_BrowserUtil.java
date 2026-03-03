package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class S_05_BrowserUtil {
    WebDriver driver;


        public WebDriver initDriver(String browserName){
            System.out.println("browser name: " + browserName);
            switch (browserName.trim().toLowerCase()){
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
                    System.out.println("Please pass the correct browser");
                    throw new S_04_BrowserException("======Invalid Browser======");

            }
            return driver;
    }
    public void launchURL(String url){ //example: https://www.google.com
            if(url.indexOf("http") != 0 || url.length() == 0){ //http should always in the beginning of url thats why checking first index!=0. not using contains because url might contain http anywhere in the url.
                throw new S_04_BrowserException("https(s) is missing");
            }
            driver.get(url);
    }

    public String getPageTitle(){
            return driver.getTitle();
    }
    public void quitBrowser(){
            driver.quit();
    }
    public void closeBrowser(){
            driver.close();
    }
}
