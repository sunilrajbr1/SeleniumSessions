package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_50_FrameHandle {
    public static void main(String[] args) throws InterruptedException {
        //frame is deprecated now, if they have implemented frame in the web app then below  are the ones:
            //frame by index
            //frame by name
            //frame by webelement
        //Sometimes, lookwise it looks like web element, we dont even know the frame is there in page.
                 // We will come to know from dom
        //frame will have document, html format like any web page dom

        //defaultContent() method is used to come out of the iframes to main page
        //Syntax: driver.switchTo().defaultContent();

        //Interview Question: How do you check how many frames are there in page?
            //We can collect the number of frames with the tag name frame using driver.findeElements(By.tagName("frame")).size() and store it in int variable
                //and print the variable.
            //        int frameCount = driver.findElements(By.tagName("frame")).size();
            //        System.out.println(frameCount);


        WebDriver driver = new ChromeDriver();
        driver.get("http://www.londonfreelance.org/courses/frames/index.html");     //page
        Thread.sleep(3000);

        int frameCount = driver.findElements(By.tagName("frame")).size();
        System.out.println(frameCount);

        //frame: deprecated
        //iframe: iframe can be as per w3c protocol

        driver.switchTo().frame(2);
        driver.switchTo().frame("main");
        driver.switchTo().frame(driver.findElement(By.name("main")));

        String header = driver.findElement(By.tagName("h2")).getText();
        System.out.println(header);


    }

}
