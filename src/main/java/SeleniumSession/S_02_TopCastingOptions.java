package SeleniumSession;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class S_02_TopCastingOptions {
    public static void main(String[] args){
        //1. valid but only for local -- only for chrome browser
        //ChromeDriver driver = new ChromeDriver();
            //pros: you can use all the methods implemented in RemoteWebDriver Ex: get() getTitle(), quit(), close() etc.,
                    // with only chrome driver. Which mean you can test with only chrome browser.
            //Cons: Cannot use multi browsers like Edge Browser, Firefox, safari etc., So. It is not recommended.

        //2. recommended and valid -- Local
        //So, that we can use all WebDriver methods(getTitle(), getUrl(), click(), sendKeys() etc.,) in chromebrowser
        //WebDriver driver = new ChromeDriver();
        //driver = new FirefoxDriver(); // we can set driver to firefox driver also

        //3.recommend and valid -- remote machine(cloud, AWS, server, machine) -- Selenoid Grid
        //WebDriver driver = new RemoteWebDriver(remoteAddress, capabilities);

        //4. valid but not recommended -- SearchContext interface has only two methods findElement, findElements()
                //we cannot use getTitle(), getUrl(), click(), sendKeys() methods.
        //SearchContext driver = new ChromeDriver();

        //5. recommended and valid. This is valid like WebDriver driver = new ChromDriver.
//        RemoteWebDriver driver = new ChromeDriver();
//        driver = new ChromeDriver();
//        driver = new FirefoxDriver();

        //6 valid but only for chrome/edge
        //ChromiumDriver driver = new ChromeDriver();

        //7. valid but not recommended
        //SearchContext driver = new RemoteWebDriver(remoteAddress, capabilities);


    }
}
