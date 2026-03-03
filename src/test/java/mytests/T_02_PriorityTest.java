package mytests;

import org.testng.annotations.Test;

public class T_02_PriorityTest {
    //Priority:
    //Syntax: @Test(priority = 1)
    //default value of priority is 0
    //return type of priority is int
    //If priority is given, then tests will execute based on priority 0, 1, 2, 3 if not given then test runs alphabetical order
    //Negative values can also given priority. Ex priority is 3, 2, -1, 0 then runs in an order -1, 0, 2, 3. But, its not a good practice.
    //If you dont give the priority and priority is set for few methods then default priority is 0, non priority ones will
            //be executed first and then priority ones will execute later.
    //If duplicate priority is set. Example @Test(priority=3) for 2 different methods then alphabetically runs.
    //Minimum value of priority is  Integer.MIN_VALUE
    //Maximum value of priority is Integer.MAX_VALUE
    //Is it a good idea to define a priority? No. Its not a good idea to set the priority
        //AAA form: Arrange, Act, Assert.
                //Dont arrange the test cases in priority
                //Act with Assert (Assertion)
        //To prove: There should be always a sequence, dont use priority. Example below
            //CRUD operations
                //CreateUserTest -> Test case 1
                    //fill the form and submit user id --> validate
                //RetrieveUserTest -> Testcase 2
                    //--fill the form and submit user id
                    //get the user/userid(123) and validate
                //UpdateUserTest -> Test case3
                    //--fill the form and submit user id
                    //get the user/userid(123)
                    //update the user/userid(456)
                //DeleteUserTest -> Test case 4
                    //--fill the form and submit user id
                    //get the user/userid(123)
                    //delete the user/userid(456)





    @Test (priority = 1)
    public void searchTest(){
        System.out.println("Search Test");
    }

    @Test (priority = 2)
    public void cartTest(){
        System.out.println("Cart Test");
    }

    @Test(priority = 3)
    public void paymentTest(){
        System.out.println("Payment Test");
    }

    @Test(priority = 3)
    public void aTest(){
        System.out.println("a test");
    }

    @Test(priority = -1)
    public void bTest(){
        System.out.println("a test");
    }

    @Test(priority = 0)
    public void cTest(){
        System.out.println("a test");
    }

    @Test
    public void dTest(){
        System.out.println("a test");
    }

    @Test(priority = 3)
    public void eTest(){
        System.out.println("a test");
    }

    @Test(priority = Integer.MAX_VALUE)
    public void fTest(){
        System.out.println("a test");
    }

    @Test(priority = Integer.MIN_VALUE)
    public void gTest(){
        System.out.println("a test");
    }


}
