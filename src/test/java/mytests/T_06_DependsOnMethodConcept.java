package mytests;

import org.testng.annotations.Test;

public class T_06_DependsOnMethodConcept {

    //one test is depending on other test. Syntax @Test(dependsOnMethods = "loginTest")
        //Before running the test case, it checks if this test case is depending on any other test case. If
        //the test case 2 depending on test case 1 then test case 1 will be executed first and then test case 2/
        //If the test case 1 itself is failing then the dependent test case status will be skipped.

    @Test
    public void loginTest(){
        System.out.println("Login Test");
        int i = 9/0;
    }

    @Test(dependsOnMethods = "loginTest")
    public void homePageTest(){
        System.out.println("home page test");
    }

    @Test(dependsOnMethods = "homePageTest")
    public void searchTest(){
        System.out.println("Search Test");
    }


}
