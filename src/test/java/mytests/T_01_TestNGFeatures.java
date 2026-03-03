package mytests;

import org.testng.annotations.*;

public class T_01_TestNGFeatures {

    /**
     * Tests will run based on alphabetical order if priority is not given
     * BS - connectWithDB
     * BT - createUser
     * BC - openBrowser
             *
             * BM - loginToApp
             * Cart Test
             * AM -- logout
             *
             * BM - loginToApp
             * Payment Test
             * AM -- logout
             *
             * BM - loginToApp
             * Search Test
             * AM -- logout
             *
     * AC -- closeBrowser
     * AT -- delete user
     * AS -- disconnect with DB
     *
     * There is no any specific order or not mandatory to @BS, BT, BC, BM, BT, AT, AM, AC, AT, AS. Whatever order you
     * keep the methods, it will pick in the same order. Even if you have not provided also, it is fine, not mandatory.
     *
     * Remember @BeforeTest will run only once and then runs all test cases annoted @Test and then @AfterTest will run.
     * But if @BeforeMethod and @AfterMethod will run everytime for each test case.
     *
     */

    //1
    @BeforeSuite
    public void connectWithDB(){
        System.out.println("BS - connectWithDB");
    }

    //2
    @BeforeTest
    public void createUser(){
        System.out.println("BT - createUser");
    }

    //3
    @BeforeClass
    public void openBrowser(){
        System.out.println("BC - openBrowser");
    }

    //4 //7 //10
    @BeforeMethod
    public void loginToApp(){
        System.out.println("BM - loginToApp");
    }

    //11
    @Test
    public void searchTest(){
        System.out.println("Search Test");
    }

    //5
    @Test
    public void cartTest(){
        System.out.println("Cart Test");
    }

    //8
    @Test
    public void paymentTest(){
        System.out.println("Payment Test");
    }


    //6 //9  //12
    @AfterMethod
    public void logOut(){
        System.out.println("AM -- logout");
    }

    //13
    @AfterClass
    public void closeBrowser(){
        System.out.println("AC -- closeBrowser");
    }

    //14
    @AfterTest
    public void deleteUser(){
        System.out.println("AT -- delete user");
    }

    //15
    @AfterSuite
    public void disconnectWithDB(){
        System.out.println("AS -- disconnect with DB");
    }

}
