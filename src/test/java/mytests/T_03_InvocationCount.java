package mytests;

import org.testng.annotations.Test;

public class T_03_InvocationCount {

    //We can provide invocationCount, which means it runs multiple times with invocationCount
        //Example if invocationCount = 10 is given, then that method runs 10 times.
        //We can also provide priority with invocationCount. Based the priority, test will run based on invocation count.

    @Test(invocationCount = 10, priority = 2)
    public void paymentTest(){
        System.out.println("Payment Test");
    }

    @Test(invocationCount = 5, priority = 1)
    public void cartTest(){
        System.out.println("Cart Test");
    }
}
