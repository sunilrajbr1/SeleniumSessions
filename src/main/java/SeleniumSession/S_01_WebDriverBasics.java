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
         *
         * Selenium uses both client-server architecture for communication and object-oriented class hierarchy for design.
         *
         * Selenium WebDriver Class Hierarchy:
         * SearchContext    => Interface. Search Context has abstract methods findElement() and findElements()
         * WebDriver    => Interface. WebDriver has its methods, non implemented get(), getUrl(), getTitle(), getCurrentURL(),
         *                  quit(), close() and it has overriden method findElement() and findElements() from
         *                  SearchContext() interface. Because WebDriver Interface inheriting SearchContext interface with "extends"
         *                  keyword.
         * RemoteWebDriver  => Class, inheriting from parent WebDriver interface using "implements" class.
         *                  This is the core implementation class of selenium. Handles the communication with browser class.
         *                  RemoteWebDriver is the main heart of this architecture. It is like RemoteWebDriver implementing
         *                  WebDriver interface extending SearchContext interface. RemoteWebDriver has many child classes
         *                  like - ChromiumDriver (ChromiumDriver is Browser engine used to develop the browser)
         * ChromiumDriver   => ChromiumDriver is a class and a child of RemoteWebDriver class. ChromiumDriver is like a Browser engine
         *                  used to develop the browser. ChromiumDriver has two child class EdgeDriver and ChromeDriver.
         *                  ChromiumDriver extends the properties from RemoteWebDriver class with "extends" driver.
         *                  WebDriver driver = new ChromeDriver();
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

        /**
         * Selenium WebDriver Architecture : Selenium WebDriver architecture explains how the test script communicates with the browser.
         * Test Script (Java / Python / C# / etc.) : Automation code written in Java, Python, etc.
         *         │
         *         ▼
         * Selenium Client Libraries (Language Bindings) : Accepts commands (Ex: driver.get("https://www.google.com) from the test script and Converts them into a standard WebDriver request (http requests)
         *         │
         *         ▼
         * W3C WebDriver Protocol (HTTP request) : WebDriver protocol uses W3C WebDriver standard to communicate with browsers. It uses http requests + json format (Ex:
         *         │
         *         ▼
         * Browser Driver (ChromeDriver / GeckoDriver / EdgeDriver)
         *         │
         *         ▼
         * Real Browser (Chrome / Firefox / Edge)
         *
         * Explanation:
         *
         * Selenium WebDriver Architecture :
         *          Selenium WebDriver architecture explains how the test script communicates with the browser.
         *
         * 1. Test Script (Java / Python / C# / etc.)
         *          Automation code written in Java, Python, etc.
         * 2. Selenium Client Libraries (Language Bindings) :
         *          Accepts commands (Selenium commands Ex: driver.get("https://www.google.com), driver.getUrl(), driver.getTitle()
         *          from the test script and Converts them into a standard WebDriver request (http requests)
         * 3. W3C WebDriver Protocol (HTTP request) :
         *          WebDriver protocol uses W3C WebDriver standard to communicate with browsers.
         *          It uses HTTP requests + JSON format.
         *              HTTP → used to send the request
         *              JSON → used to structure the data inside the request/response
         *              Example 1: Open the website. Meaning to Open the given URL in the browser.
         *                  Selenium Java code:
         *                      driver.get("https://example.com");
         *                  HTTP Request:
         *                      POST /session/{sessionId}/url
         *                      Content-Type: application/json
         *                  JSON Body:
         *                      {
         *                          "url": "https://example.com"
         *                      }
         *               Example 2: Find an Element. Meaning to Locate element with id username.
         *                  Selenium Java code:
         *                      driver.findElement(By.id("username"));
         *                  HTTP Request:
         *                      POST /session/{sessionId}/element
         *                      Content-Type: application/json
         *                  JSON Body:
         *                      {
         *                          "using": "id",
         *                          "value": "username"
         *                      }
         * 4. Browser Drivers:
         *              They receive HTTP requests from Selenium (via client libraries & WebDriver protocol).
         *              They translate these generic Selenium commands into browser-specific instructions.
         *                  Examples:
         *                          ChromeDriver
         *                          GeckoDriver
         *                          EdgeDriver
         *                  Example:
         *                      Selenium command
         *                          driver.get("https://example.com");
         *                      Client library → HTTP request + JSON
         *                      ChromeDriver → Tells Chrome browser: “Open this URL”
         *                  Examples:
         *                  ChromeDriver
         *                  GeckoDriver
         *                  EdgeDriver
         *
         * 5. Browser:
         *              The real browser executes the command like opening a website.
         *              Examples:
         *                  Google Chrome
         *                  Mozilla Firefox
         *                  Microsoft Edge
         *
         *                  This is the actual browser where the action happens.
         *                  Receives instructions from the driver
         *                  Executes actions like:
         *                      Open a URL
         *                      Click a button
         *                      Enter text
         *                      Navigate pages
         *                      Returns status/results back to Selenium via the driver
         *
         *   Note: Selenium uses both client-server architecture for communication and object-oriented class hierarchy for design.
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
