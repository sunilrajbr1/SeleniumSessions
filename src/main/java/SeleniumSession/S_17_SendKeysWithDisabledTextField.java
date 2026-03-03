package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_17_SendKeysWithDisabledTextField {
    public static void main(String[] args) {
        // You will get ElementNotInteractableException: element not interactable when you try to interact with the disabled field
        WebDriver driver = new ChromeDriver();
        driver.get("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");

        //ElementNotInteractable exception because input text field is disabled
        driver.findElement(By.id("pass")).sendKeys("sunil"); //ElementNotInteractable exception because input text field is disabled
        driver.findElement(By.id("pass")).click(); //no exception button it will not click if element is disabled.




    }

}
