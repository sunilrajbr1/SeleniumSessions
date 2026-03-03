package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

public class S_23_FindElementsUtil {
    //Famous interview questions: How do you get the name of all links available in the pages and count of all links
        static WebDriver driver;
    public static void main (String[] args){
        driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

        //driver.findElements(By.tagName("a"));
        By links = By.tagName("a");
        By images = By.tagName("img");

        int linksCount = getElementsCount(links);
        System.out.println(linksCount);

        int imagesCount = getElementsCount(images);
        System.out.println(imagesCount);

        List<String> eleTextList = getElementsTextList(links);

        System.out.println(eleTextList.contains("About Us"));
        System.out.println(eleTextList.contains("Contact Us"));

        printElementTextList(links);
    }

    public static void printElementTextList(By locator){
        List<String> eleTextList = getElementsTextList(locator);
        for(String e: eleTextList){
            System.out.println(e);
        }
    }

    //Famous interview questions: How do you get the name of all links available in the pages and count of all links
    public static List<String> getElementsTextList(By locator){
        List<WebElement> eleList = getElements(locator);
        List<String> eleTextList = new ArrayList<>();
        for(WebElement e : eleList){
            String eleText = e.getText();
            if(eleText.length() != 0){
                eleTextList.add(eleText);
            }
        }
        return eleTextList;
    }

    public static int getElementsCount(By locator){
        return getElements(locator).size();
    }

    public static List<WebElement> getElements(By locator){
        return driver.findElements(locator);
    }
}
