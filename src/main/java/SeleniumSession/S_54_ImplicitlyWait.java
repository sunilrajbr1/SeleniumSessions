package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class S_54_ImplicitlyWait {
    public static void main(String[] args){
        //Implicitly wait is the Global Wait
            //Once you give the implicitlyWait then it will wait for the given seconds for rest of the webelements.
                //Example if 10 seconds implicitly wait is given for login page, then it takes 10 seconds for login page loading
                    //and skips 8 seconds if loaded in 2 seconds and tries to wait to enter username, and tries to wait to enter
                    //password and tries to wait to click Login button since implicitlyWait is given for 10 seconds untill it changes.
                    //But the problem with implicitly wait is login page is already loaded, why does it has to go through
                    //implicitly wait for 10 seconds and go enter username. it is not required. that is the problem with the implicitly wait.
                    //Another disadvantage is, it cannot be applied for specific web elements
                    //Another disadvantage is, it cannot be applied for non web elements: title, url, windows, JS popups
                    //Another disadvatage is if 10 secs given as implicitlyWait and if element is not visible within 10 seconds,
                    //then it gives NoSuchElementException.
                    //Only Good thing is, it skips 8 seconds if element is visible though you give 10 seconds.
        WebDriver driver = new ChromeDriver();
        //implcitly Wait => Global Wait => Applies for all web element
        //driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); //depricated in Sel 4. it was there in selenium 3
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // Selenium 4. implicitlyWait 10 secs
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

        //login page: 10 seconds
        driver.findElement(By.id("input-email")).sendKeys("test@gmail.com");
        //10secs: 2secs: 2secs
        //10secs: 12secs: NoSuchElementException
        //10secs: 5secs: 5secs

        driver.findElement(By.id("input-password")).sendKeys("test@123"); //10seconds
        driver.findElement(By.id("//input[@value='Login']")).click(); //10 secs

        //home page => 20 secs
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //implicitlyWait 20 secs
        //e4
        //e5
        //e6

        //login page => 10 secs
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //implicitlyWait 20 secs

        //register page => 15 secs
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); //implicitlyWait 5 secs

        //search page => 0 secs
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0)); //implicitlyWait 0 secs -- nullify of imp wait

        //home page => 0 secs
        //e7 e8 e9



    }
}
