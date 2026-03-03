package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_22_FetchTotalTextFieldValue {
    static WebDriver driver;
    public static void main(String[] args) {
        /**
         * Interview Question: How do you capture the text entered in the input text field?
         * In the input field, example: Username field you enter your email id,
         * after entering how do you get the entered text from Username field?
         *
         * Answer: You have to use getAttribute with value attribute if value attribute is there.
         * Sometimes value attribute is hidden, still you can use value attribute.
         * If not then we have to find other attribute commonly used by developers in the page.
         *
         */
//        WebDriver driver = new ChromeDriver();
//        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");
//
//        driver.findElement(By.id("input-email")).sendKeys("test@test.com"); //entering manually email id in the text field
//        String text = driver.findElement(By.id("input-email")).getAttribute("value"); //capturing the text after entering manually in the text field
//        System.out.println(text);

        //creating common method
        driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

        By emailId = By.id("input-email");
        doSendKeys(emailId, "test@test.com");
        String v1 = doElementGetAttribute(emailId, "value");
        System.out.println(v1);


    }

    public static String doElementGetAttribute(By locator, String attrName){
        return getElement(locator).getAttribute(attrName);
    }
    public static void doSendKeys(By locator, String value){
        getElement(locator).sendKeys(value);
    }
    public static WebElement getElement(By locator){
        return driver.findElement(locator);
    }

}
