package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.time.Duration;
import java.util.Locale;

public class U_06_BaseTest {
    protected WebDriver driver;

    @Parameters({"url", "browser"})
    @BeforeTest
    public void setUp(String url, String browserName){
        System.out.println("Browser is: " + browserName);

        switch(browserName.toLowerCase().trim()){
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            default:
                System.out.println("Please supply the right browser...: " + browserName);
                throw new IllegalArgumentException("Wrong Browser: " + browserName);
        }


        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
    }

    @AfterTest
    public void tearDown(){
        driver.quit();
    }

}
