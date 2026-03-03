package UITests;

import base.U_06_BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class U_05_OrangeHRMTest extends U_06_BaseTest {
    @Test(priority = 1)
    public void pageTitleTest() {
        String actualTitle = driver.getTitle();
        System.out.println("Actual Title: " + actualTitle);
        Assert.assertEquals(actualTitle, "30-Day Advanced Free Trial | HR Software | HRMS | OrangeHRM");
    }

    @Test(priority = 2)
    public void pageURLTest(){
        String actualURL = driver.getCurrentUrl();
        System.out.println("Actual URL:" + actualURL);
        Assert.assertTrue(actualURL.contains("30-day-free-trial"));
    }

}

