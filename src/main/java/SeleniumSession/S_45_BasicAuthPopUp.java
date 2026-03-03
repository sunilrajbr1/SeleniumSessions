package SeleniumSession;

import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_45_BasicAuthPopUp {

    //Auth pop ups are not JS alerts
    //can not switch to auth pop ups
    public static void main(String[] args){
        String username = "admin";
        String password = "admin";

        WebDriver driver = new ChromeDriver();
        //driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");

        //driver.get("https://"+username+ ":" + password+ "@" + "the-internet.herokuapp.com/basic_auth");

        //HasAuthentication solution work only with chrome and edge browser:
        ((HasAuthentication)driver).register(() -> new UsernameAndPassword(username, password));
        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");


        //recaptcha
        // 1. no automation
        // QA/Dev/Stage: Disable Captcha
        // hard code the captcha value in QA/Dev
    }
}
