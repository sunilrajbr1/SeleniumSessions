package SeleniumSession;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_44_JSPopUpHandling {
    //Three Different types of java script alerts
        //1. alert : it gives an information. alert("hello");
        //2. confirm : message with OK or Cancel buttons. confirm("hello"); OK and Cancel buttons will be there in JS Confirm alert.
        //3. prompt : Message and Text field with OK and Cancel buttons. Only one text field will be there in JS Prompt alert.

    //We have to use switch from browser to js alert specifically,
        // But after it clicks OK button then it automatically switches from alert to browser in JSPopup.
        // But in window handling, we to specifically switch from one window to other window

    //driver.switchTo().alert() return Alert interface reference type.
        //Alert alert = driver.switchTo().alert();
            //Alert is interface in selenium. driver.switchTo().alert() returns Alert interface reference type.
        //        Alert alert = driver.switchTo().alert();
        //        String text = alert.getText();
        //        System.out.println(text);
        //        alert.accept(); //clicks OK button on the alert popup
        //        alert.dismiss();    //Cancels the alert pop up

    //NoAlertPresentException is displayed when no such alert in case of no JS popup on the page

    //JS popups will displayed one at a time, not multiple times on the page.


    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        //1. alert
//        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
//        Thread.sleep(3000);
//        Alert alert = driver.switchTo().alert();
//        String text = alert.getText();
//        System.out.println(text);
//        alert.accept(); //clicks OK button on the alert popup
//        //alert.dismiss();    //Cancels the alert pop up

        //2. confirm:
//        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
//        Thread.sleep(3000);
//        Alert alert = driver.switchTo().alert();
//        String text = alert.getText();
//        System.out.println(text);
//        alert.accept(); //clicks OK button on the alert popup
//        //alert.dismiss();    //Cancels the alert pop up

        //2. prompt: only one text field
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        Thread.sleep(3000);
        Alert alert = driver.switchTo().alert();
        String text = alert.getText();
        System.out.println(text);

        alert.sendKeys("Hello World"); //only one sendKeys is allowed. only one text field is allowed in jsalert.
        Thread.sleep(3000);
        alert.accept(); //clicks OK button on the alert popup
        //alert.dismiss();    //Cancels the alert pop up

    }
}
