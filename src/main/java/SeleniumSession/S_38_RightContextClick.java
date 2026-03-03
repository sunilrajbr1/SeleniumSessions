package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class S_38_RightContextClick {
    static WebDriver driver;
    public static void main(String[] args){
        driver = new ChromeDriver();
        driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
        //right click -> context click both are same

        Actions act = new Actions(driver);

        act.contextClick(driver.findElement(By.xpath("//span[text()='right click me']"))).perform();
        List<WebElement> optionsList = driver.findElements(By.cssSelector("ul.context-menu-list span"));
        System.out.println(optionsList.size());


        for(WebElement e : optionsList){
            String text = e.getText();
            System.out.println(text);
            if(text.equals("Copy")){
                e.click();
                break;
            }
        }

    }
}
