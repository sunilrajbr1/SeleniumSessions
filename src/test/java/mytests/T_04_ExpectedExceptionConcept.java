package mytests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class T_04_ExpectedExceptionConcept {

    //expectedExceptions is usefull for negative scenarios. Example, if you think you will get NoSuchElementException
        //in the selenium script, then you can add Test(expectedExceptions = NoSuchElementException.class) annotation to
        //the testcase. Then that exception will be ignored and gives the test case status pass.

    //2. If you give Arithmatic exception but gettin NullpointerException and it is not given in expectedExceptions
            // then it will not ignore, test will give NullPointerException. So we have to give in the annotation both
            // @Test(expectedExceptions = {ArithmeticException.class, NullPointerException.class})

    //3. This is not Exception Handling, we are just handling the exception to give the status of the test case passed, ignore exceptions.
            //Exception Handling will be handled by try catch


    int age;

    @Test(expectedExceptions = ArithmeticException.class)
    public void paymentTest(){
        System.out.println("Payment Test");
        int i = 9/0;
    }

    //2. If you give Arithmatic exception but gettin NullpointerException and it is not given in expectedExceptions
    // then it will not ignore, test will give NullPointerException. So we have to give in the annotation both
    // @Test(expectedExceptions = {ArithmeticException.class, NullPointerException.class})
    @Test(expectedExceptions = {ArithmeticException.class, NullPointerException.class})
    public void cartTest(){
        System.out.println("Cart Test");
        int i = 9/2;

        T_04_ExpectedExceptionConcept obj = null;
        obj.age = 20; //NullPointerException
    }
}
