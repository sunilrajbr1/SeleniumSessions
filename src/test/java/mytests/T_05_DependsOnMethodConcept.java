package mytests;

import org.testng.annotations.Test;

public class T_05_DependsOnMethodConcept {

    @Test(expectedExceptions = {ArithmeticException.class, NullPointerException.class})
    public void cartTest(){
        System.out.println("Cart Test");
        int i = 9/2;

        T_04_ExpectedExceptionConcept obj = null;
        obj.age = 20; //NullPointerException
    }
}
