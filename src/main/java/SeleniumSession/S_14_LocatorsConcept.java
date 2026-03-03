package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_14_LocatorsConcept {
    public static void main(String[] args){
        //locators in Selenium:
        //Create web element (FE) + perform action
        //By is the class.
            //id, name, className, xpath, cssSelector, linkText, partialLinkText, tagName are all static methods in By class
        //Below are the 8 locators:
        //id
        //name
        //className
        //xpath
        //cssSelector
        //linkText
        //partialLinkText
        //tagName

        WebDriver driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

        //1. id: is a attribute in the dom html: unique
        driver.findElement(By.id("input-firstName")).sendKeys("Surya");

        //2 name: is a attribute but can be duplicate
        driver.findElement(By.name("input-firstName")).sendKeys("Surya");

        //3. className: is a attribute, but can be duplicate.
        driver.findElement(By.className("form-control")).sendKeys();

        //4. xpath: is not a attribute. Address of the webelement in DOM
        driver.findElement(By.xpath("//*[@id=\"input-firstname\"]")).sendKeys();

        //5. cssSelector: is not a attribute. Address of the webelement in DOM
        driver.findElement(By.cssSelector("#input-lastname")).sendKeys();

        //6. linkText: only for links but texts can be duplicate
        driver.findElement(By.linkText("Forgotten Password")).click();

        //7. PartialLinkText: only for links but texts can be duplicate
        driver.findElement(By.linkText("Forgotten")).click();

        //8. tagName:
        String header = driver.findElement(By.tagName("h1")).getText();
        System.out.println(header);
        if(header.equals("Register Account")){
            System.out.println("PASS");
        }
        else{
            System.out.println("FAIL");
        }


    }
}
