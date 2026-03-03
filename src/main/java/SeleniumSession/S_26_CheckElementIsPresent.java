package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class S_26_CheckElementIsPresent {
    //How to check how many elements are there ?
    //Check if the element is present, or not, how many number of elements.

    //Interview question: isDisplayed() method with Find Element gives NoSuchElement Exception. We can handle better
        //with FindElements().size() methods then check if the element is present like below example:

    //Problem with isDisplayed() method is if element is not present or wrong then it will throw NoSuchElementException().
    //it will go to try and catch the exception and return true or false.
    //So, We can handle better with findElements() method, and check if element is present with findElements by size,
    //because if the element is wrong or not present then it will give empty array list, it will not throw error.

    static WebDriver driver;

    public static void main(String[] args) {
        driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

//        By logo = By.className("img-responsive");
//        int count = driver.findElements(logo).size();
//        if(count == 1){
//            System.out.println("logo is present");
//        }
//        else{
//            System.out.println("logo is not present");
//        }
        By logo = By.className("img-responsive");
        By rightPaneLinks = By.xpath("//div[@class='list-group']/a");
        By naveen = By.id("test");
        By forgotPwdLink = By.linkText("Forgotten Password");
        System.out.println(isElementPresent(logo));
        System.out.println(isElementPresent(logo, 1));
        System.out.println(isElementPresent(rightPaneLinks, 13));
        System.out.println(isElementPresent(logo, 0));
        System.out.println(isElementPresentMultipleTimes(forgotPwdLink));

    }



    public static boolean isElementPresent(By locator, int expectedElementCount){
        if(getElementsCount(locator) == expectedElementCount){
            return true;
        }
        return false;
    }
    public static boolean isElementPresent(By locator){
        if(getElementsCount(locator) == 1){
            return true;
        }
        return false;
    }

    public static boolean isElementNotPresent(By locator){
        if(getElementsCount(locator) == 0){
            return true;
        }
        return false;
    }

    public static boolean isElementPresentMultipleTimes(By locator){
        if(getElementsCount(locator) >= 1){
            return true;
        }
        return false;
    }

    public static List<WebElement> getElements(By locator){
        return driver.findElements(locator);
    }
    public static int getElementsCount(By locator){
        return getElements(locator).size();
    }
}
