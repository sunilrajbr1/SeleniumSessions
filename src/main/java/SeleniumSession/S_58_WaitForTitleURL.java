package SeleniumSession;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class S_58_WaitForTitleURL {
    static WebDriver driver;
    public static void main(String[] args){
        driver = new ChromeDriver();
        driver.get("https://classic.crmpro.com");
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////        if(wait.until(ExpectedConditions.titleIs("Free CRM software for customer relationship management, sales, and support"))){
////            System.out.println(driver.getTitle());
////        }
////        else {
////            System.out.println("Title is not matched");
////        }
//        boolean flag = false;
//        try{
//            flag = wait.until(ExpectedConditions.titleIs("Free CRM software for customer relationship"));
//            flag = true;
//        }
//        catch (TimeoutException e){
//            System.out.println("Title is not matched");
//        }
//        if(flag){
//            System.out.println("PASS");
//        }
//        else{
//            System.out.println("FAIL");
//        }
        //waitForTitle("test software", 5);

        String title = getPageTitleIs("test software", 5);
        System.out.println(title);

        String titleContains = getPageTitleContains("Free CRM software for customer relationship management, sales, and support", 5);
        System.out.println(titleContains);
    }

    public static String getPageTitleIs(String expectedTitle, int timeOut){
        if(waitForTitle(expectedTitle, timeOut)){
            return driver.getTitle();
        }
        else {
            return "-1";
        }
    }

    public static String getPageTitleContains(String expectedTitle, int timeOut){
        if(waitForTitleContains(expectedTitle, timeOut)){
            return driver.getTitle();
        }
        else {
            return "-1";
        }
    }

    public static boolean waitForTitle(String expectedTitle, int timeOut){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
        boolean flag = false;
        try{
            return wait.until(ExpectedConditions.titleIs(expectedTitle)); //if the title is not matched then it will throw timeOut exception.
        }
        catch (TimeoutException e){
            System.out.println("Title is not matched");
            return flag;
        }
    }

    public static boolean waitForTitleContains(String expectedTitle, int timeOut){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
        boolean flag = false;
        try{
            return wait.until(ExpectedConditions.titleContains(expectedTitle)); //if the title is not matched then it will throw timeOut exception.
        }
        catch (TimeoutException e){
            System.out.println("Title is not matched");
            return flag;
        }
    }

    public static String getPageURLContains(String fractionURL, int timeOut){
        if(waitForURLContains(fractionURL, timeOut)){
            return driver.getCurrentUrl();
        }
        else {
            return "-1";
        }
    }

    public static boolean waitForURLContains(String fractionURL, int timeOut){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
        boolean flag = false;
        try{
            return wait.until(ExpectedConditions.urlContains(fractionURL)); //if the title is not matched then it will throw timeOut exception.
        }
        catch (TimeoutException e){
            System.out.println("URL is not matched");
            return flag;
        }
    }
}
