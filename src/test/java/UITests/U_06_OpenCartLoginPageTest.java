package UITests;

import base.U_06_BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class U_06_OpenCartLoginPageTest extends U_06_BaseTest {
    //Use case: in opencart application, search for the any product like "Macbook" and select "Macbook Pro" product
                        //Search "imac" and select "iMac" product
                        //Search "samsung" and select "Samsung Galaxy Tab 10.1"
                        //Search "samsung" and select "Samsung SyncMaster 941Bw"

    //Answer: This can be achieved with DataProvider in testNG.
        // Data Driven approach: fetch the test data from data providers: testng Data Provider, excel sheet, csv, json
        // Also called, Parameterization of test cases.

    //DataProvider VS Excel Sheet VS CSV: Test Data
        //Better to go with DataProvider if there are 10 or 20+ data you are passing.
            //If passing more than 100 then you have to use excel. The disadvantage of using excel, it is not multi threading.
            //one test can use one excel. If you want to run second testcase to pick same excel when first one is still usign, the it will give exception.
            //Other disadvantages of excel sheet is we have to depend on third party apache poi, and it is easy to delete
            //rows and columns in excel sheet
        //if we have smaller set of data then go for DataProvider or CSV. CSV is light weight. CSV is not
            //dependent on any third party like excel depending on third party apache poi.
            //CSV can easily interact with java code.




    @DataProvider
    public Object[][] getSearchData(){
        return new Object[][]{
                {"macbook", "MacBook Pro"},
                {"imac", "iMac"},
                {"samsung", "Samsung Galaxy Tab 10.1"},
                {"samsung", "Samsung SyncMaster 941BW"}
        };
    }

    @Test(dataProvider = "getSearchData")
    public void searchTest(String searchKey, String productName){
        driver.findElement(By.xpath("//input[@placeholder='Search']")).clear();
        driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys(searchKey);
        driver.findElement(By.cssSelector("div#search button")).click();
        driver.findElement(By.linkText(productName)).click();
        String header = driver.findElement(By.tagName("h1")).getText();
        System.out.println(header);
        Assert.assertEquals(header, productName);

    }

}
