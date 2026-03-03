package SeleniumSession;

import org.openqa.selenium.chrome.ChromeDriver;

public class S_01_WebDriverBasics {
    public static void main(String[] args){
        //Manual test case
            //open chrome browser
            //enter url
            //get the title
            //actual vs expected: Validation or checkpoint
            //close browser

        /**
         * Selenium Architecture:
         * SearchContext    => Interface. Search Context has abstract methods findElement() and findElements()
         * WebDriver    => Interface. WebDriver has its methods, non implemented getUrl(), getTitle(), getCurrentURL(),
         *                  quit(), close() and it has overriden method findElement() and findElements() from
         *                  SearchContext() class. Because WebDriver Interface inheriting Search interface with "extend"
         *                  keyword.
         * RemoteWebDriver  => Class, inheriting from parent WebDriver interface using "implements" class.
         *                  RemoteWebDriver is the main heart of this architecture. It is like RemoteWebDriver implementing
         *                  WebDriver interface extending SearchContext interface. RemoteWebDriver has many child classes
         *                  like - ChromiumDriver (ChromiumDriver is Browser engine used to develop the browser)
         * ChromiumDriver   => ChromiumDriver is a class and a child of RemoteWebDriver class. ChromiumDriver is like a Browser engine
         *                  used to develop the browser. ChromiumDriver has two child class EdgeDriver and ChromeDriver.
         *                  ChromiumDriver extends the properties from RemoteWebDriver class with "extends" driver.
         * EdgeDriver     => EdgeDriver is class and child of ChromiumDriver class and extends the properties
         *                  from ChromiumDriver class with extends keyword.
         * ChromeDriver     => ChromeDriver is class and child of ChromiumDriver class and extends the properties
         *                  from ChromiumDriver class with extends keyword.
         * SafariDriver     => SafariDriver is a direct child of RemoteWebDriver class and inherits the properties of
         *                  RemoteWebDriver class with "extends" keyword.
         * FirefoxDriver    => FirefoxDriver is a direct child of RemoteWebDriver class and inherits the properties of
         *                  RemoteWebDriver class with "extends" keyword.
         * IEDriver         => IEDriver is a direct child of RemoteWebDriver class and inherits the properties of
         *                  RemoteWebDriver class with "extends" keyword.
         *
         */

        //open chrome browser
        ChromeDriver driver = new ChromeDriver();
        //enter url
        driver.get("https://www.google.com/");
        //get the title
        String title = driver.getTitle();
        System.out.println("Title of the webpage: " + title);
        //actual vs expected: Validation or checkpoint
        if(title.equals("Google")){
            System.out.println("Correct title -- Pass");
        }
        else{
            System.out.println("Incorrect title -- Fail");
        }
        //automation steps + validation point ==> automation testing.
        //close browser
        driver.quit();

        /**
         * Client (Script in Intellij or eclipse - java, python etc) -> Server (ChromDriver.exe, geckoDriver.exe) -> Browser (Google.com, yahoo.com(
         * From Selenium 4, SeleniumManager will take care of autodownloading the latest ChromeDriver.exe or geckoDriver.exe etc.m
         *
         *
         * *
         * */



    }
}
