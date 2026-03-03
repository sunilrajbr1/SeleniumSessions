package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Arrays;
import java.util.List;

public class S_20_MultipleElements {
    public static void main(String[] args){
        //Single Element => FindElement => return type is WebElement
        //Multiple Element => FindElements => return type is WebElements
        //total links
        //print the text of each link and ignore the blank test
        //find out broken links

        WebDriver driver = new ChromeDriver();
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        List<WebElement> linksList = driver.findElements(By.tagName("a"));
        int totalLinks = linksList.size();
        System.out.println("Total Links: " + totalLinks);

        //index:
        for(int i = 0; i < totalLinks; i++){
            String text = linksList.get(i).getText();
            if(text.length() != 0){
                System.out.println(i + " = " + text);
            }
        }
        System.out.println("*********************************************");

        //with for each loop:
        int count = 0;
        for(WebElement e : linksList){
            String text = e.getText();
            if(text.length() != 0){
                System.out.println(count + " = " + text);
            }
            count++;
        }


    }
}
