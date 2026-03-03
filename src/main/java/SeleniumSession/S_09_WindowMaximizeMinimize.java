package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_09_WindowMaximizeMinimize {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();    //maximizing the window
        driver.manage().window().fullscreen();  //It will try to adjust the screen size according your laptop.
        driver.manage().window().minimize();    //minimizes the window.
        driver.manage().window().maximize();    //maximizing the window
        driver.get("https://www.google.com");
        driver.quit();
    }
}
