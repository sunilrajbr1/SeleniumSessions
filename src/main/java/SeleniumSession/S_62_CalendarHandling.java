package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_62_CalendarHandling {
    static WebDriver driver;
    public static void main(String[] args){
        driver = new ChromeDriver();
        driver.get("http://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");
        driver.findElement(By.id("datepicker")).click();
        //rough code
//        String actMonYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
//        System.out.println(actMonYear);
//
//        while(!actMonYear.equalsIgnoreCase("September 2026")){
//            //click on next icon
//            driver.findElement(By.xpath("//span[text()='Next']")).click();
//            actMonYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
//        }
//        selectDate("15");

        selectFutureDate("December 2026", 20);
        //selectFutureDate("December 2026", 35);
        //selectFutureDate("December 2026", 0);
        //selectFutureDate("February 2026", 29);

    }

    public static void selectFutureDate(String expMonthYear, int day){
        if(day > 31){
            System.out.println("Wrong date is passed... please pass the right date... : " + day);
            return;
        }
        if(day <= 0){
            System.out.println("Wrong date is passed... please pass the right date... : " + day);
            return;
        }
        if(expMonthYear.contains("February") && day > 29){
            System.out.println("Wrong date is passed... please pass the right date for February... : " + day);
            return;
        }
        String actMonYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
        System.out.println(actMonYear);

        while(!actMonYear.equalsIgnoreCase(expMonthYear)){
            //click on next icon
            driver.findElement(By.xpath("//span[text()='Next']")).click();
            actMonYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
        }
        selectDate(day);
    }

    public static void selectDate(int day){
        driver.findElement(By.xpath("//a[text()='"+day+"']")).click();
    }
}
