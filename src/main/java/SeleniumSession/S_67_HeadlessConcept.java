package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class S_67_HeadlessConcept {
    public static void main(String[] args){
        //Headless:
            //No Browser activity
            //Without opening browser, will run in the back. Meaning, no browser visible
            //Testing is happening bechind the scenes
            //It is faster because no browser activity
            //It is useful when you want to run in
                // Jenkins server because jenkins uses Linux server (because linux cant open browser)
                // Cloud machine in Linux server (because linux cant open browser)
            //Usually, headless is not recommended, because enduser will run with browser only not headless

            //Syntax: There is one ChormeOptions Class, create an object of this class. Then, with that object
                // ChromeOptions co = ChromeOptions()
                //call addArguments method and pass the value ("--headless).
                //Then pass this object with WebDriver object. WebDriver driver = new ChromeDriver(co)

            //Similary for Firefox Browser
            //By EdgeBrowser you have to use "--headless" to pass in eo.argument.

        //Same for Incognito mode: (No browser history saved)
        //co.addArguments("--incognito"); for chrome
        //fo.addArguments("--incognito"); for firefox
        //eo.addArguments("--inPrivate"); for edge


        ChromeOptions co = new ChromeOptions();
        co.addArguments("--headless");
        //co.addArguments("--incognito");
        WebDriver driver = new ChromeDriver(co);
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        System.out.println("title: " + driver.getTitle());
        driver.findElement(By.linkText("Forgotten Password"));
        System.out.println("title of the link: " + driver.getTitle());
        driver.quit();

    }
}
