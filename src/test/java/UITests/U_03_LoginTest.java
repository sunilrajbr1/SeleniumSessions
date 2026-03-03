package UITests;

import base.U_06_BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class U_03_LoginTest extends U_06_BaseTest {

    @Test(priority = 1)
    public void pageTitleTest(){
        String actualTitle = driver.getTitle();
        System.out.println("Actual Title: " + actualTitle);
        Assert.assertEquals(actualTitle, "Account Login");
    }

    @Test(priority = 2)
    public void pageURLTest(){
        String actualURL = driver.getCurrentUrl();
        System.out.println("Actual URL:" + actualURL);
        Assert.assertTrue(actualURL.contains("route=account/login"));
    }

    @Test(priority = 3)
    public void pageLogoTest(){
        Assert.assertTrue(driver.findElement(By.cssSelector("img.img-responsive")).isDisplayed());
    }
}
