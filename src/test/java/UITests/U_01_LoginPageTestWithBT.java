package UITests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class U_01_LoginPageTestWithBT {

    //Difference between @BeforeTest @AfterTest and @BeforeMethod @AfterMethod (Interview question as well):
    //Remember @BeforeTest will run only once and then runs all test cases annoted @Test and then @AfterTest will run.
    //But if @BeforeMethod and @AfterMethod will run everytime for each test case.

    //@BeforeTest @AfterTest:
        //If you have written 100 tests With BeforeTest and AfterTest and if 5th test case is failed then rest 95 test cases will failed.
            //So, total percentage of execution is 5/100 = 5% only. Bad approach. But it is good for Sanity Testing.
    //@BeforeMethod @AfterMethod:
        //If you have written 100 tests With BeforeMethod and AfterMethod and if 5th test case is failed then rest 95 test cases will still be executed.
            //So, total percentage of execution is 1/100 = 99%. Good Approach. But it is good for Regression Testing.
            //Performance is little slow but execution percentage will be more.


    //One test should have one assertion. That's a good practice. AAA. Because, one assertion is failed then all assertion gets
        //failed if multiple assertion is used in one test case.

    WebDriver driver;

    @BeforeTest
    public void setUp(){
        driver = new ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void pageTitleTest(){
        String actualTitle = driver.getTitle();
        System.out.println("Actual Title: " + actualTitle);
        Assert.assertEquals(actualTitle, "Account Login");
    }

    @Test
    public void pageURLTest(){
        String actualURL = driver.getCurrentUrl();
        System.out.println("Actual URL:" + actualURL);
        Assert.assertTrue(actualURL.contains("route=account/login"));
    }

    @Test
    public void pageLogoTest(){
        Assert.assertTrue(driver.findElement(By.cssSelector("img.img-responsive")).isDisplayed());
    }

    @AfterTest
    public void tearDown(){
        driver.quit();
    }
}
