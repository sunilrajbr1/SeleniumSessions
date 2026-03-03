package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_08_NavigationMethods {
    public static void main(String[] args) throws InterruptedException {
        /**
         * driver.get() and navigate.to(). Both get() and to() methods are exactly same.
         * to() method internally calling get() method only.
         *
         * The only difference between to() and get() methods are:
         * driver.get("https://www.google.com");    => same
         * driver.navigate.to("https://www.amazon.com");    => same
         * driver.navigate.to(new URL("https://www.amazon.com");    => to() method will help to create URL object. This is the only difference.
         *
         */



        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        System.out.println(driver.getTitle());

        Thread.sleep(1500); //Thread is class in java and sleep is static method

        driver.navigate().to("https://www.amazon.com");
        System.out.println(driver.getTitle());
        Thread.sleep(1500);

        driver.navigate().to("https://www.google.com");
        System.out.println(driver.getTitle());

        driver.navigate().back();
        System.out.println(driver.getTitle());
        Thread.sleep(1500);

        driver.navigate().forward();
        System.out.println(driver.getTitle());
        Thread.sleep(1500);


        driver.navigate().to("https://www.amazon.com");
        System.out.println(driver.getTitle());

       //  Difference between get() and to() methods:
//        driver.get("https://www.google.com");    => same
//        driver.navigate.to("https://www.amazon.com");    => same
//        driver.navigate.to(new URL("https://www.amazon.com");    => to() method will help to create URL object. This is the only difference.

        driver.navigate().refresh(); // We have to careful when using refresh() method, we will get StaleElementReferenceException
                                    // because dom will be refreshed and reloaded which means elements are also reloaded
                                    // then if driver is trying to click on the button, then you will get StaleElementRefernceException.
        driver.quit();
    }
}
