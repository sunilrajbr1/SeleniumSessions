package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_52_NestedFrameHandle {
    //Use case: How do we handle nested frames? if you have 3 frames
        //from page switch the to frame 1, frame 2, frame 3
            //if we want to perform any action in frame 2 if i am in frame 3 then i will use parentFrame() method and perform action.
    //parentFrame():
        //Backward switching: child frame to parent frame. driver.switchTo().parentFrame(); Example frame 3 to frame 2
        //parentFrame(): switches from child frame to parent frame. not to the main page.
            //if you are frame 3, the you will be back to frame 2
            //But, if you are already in frame 1 the parent is main page then parentFrame() will bring back to main page in this case.
        //if you want to come back from frame 3 to all the way to main page then defaultContent(). driver.switchTo().defaultContent()
    //defaultContent():
        //Switches back from any frame to main page. Syntax driver.switchTo().defaultContent()



    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://selectorshub.com/iframe-scenario/"); //page

        Thread.sleep(3000);
        driver.switchTo().frame("pact1"); //frame1
        driver.findElement(By.id("inp_val")).sendKeys("Testing");

        driver.switchTo().frame("pact2"); //frame2
        driver.findElement(By.id("jex")).sendKeys("Automation");

        driver.switchTo().frame("pact3"); //frame3
        driver.findElement(By.id("glaf")).sendKeys("Good Package");

        //frame3 to frame2
        driver.switchTo().parentFrame();    //frame2
        driver.findElement(By.id("jex")).sendKeys(" Selenium");

        driver.switchTo().parentFrame(); //frame1
        driver.findElement(By.id("inp_val")).sendKeys(" With Passion");

        //driver.switchTo().defaultContent();
        driver.switchTo().parentFrame(); // if parent is browser then it will switch to browser page
        String header = driver.findElement(By.tagName("h3")).getText();
        System.out.println(header);

        //You can also write like this for Forward direction
//        driver.switchTo().frame("pact1")
//                .switchTo().frame("pact2")
//                .switchTo().frame("pact3")
//                .findElement(By.id("glaf"))
//                .sendKeys(" Selenium");

        //You can also write lik this for Backward direction
//        driver.switchTo().frame("pact1")
//                .switchTo().frame("pact2")
//                .switchTo().frame("pact3")
//                .switchTo().parentFrame()
//                .switchTo().parentFrame()
//                .switchTo().defaultContent();

    }
}
