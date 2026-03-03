package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class S_24_GoogleSearch {

    //Interview
    static WebDriver driver;
    public static void main(String args[]) throws InterruptedException{
        driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

//        driver.findElement(By.name("q")).sendKeys("selenium");
//        Thread.sleep(3000);
//
//        By suggestions = By.xpath("//ul/li//div[@class='wM6W7d']/span");
//        List<WebElement> suggList = driver.findElements(suggestions);
//        System.out.println(suggList.size());
//
//        for(WebElement e: suggList){
//            String text = e.getText();
//            System.out.println(text);
//            if(text.contains("selenium")){
//                e.click();
//                break;
//            }
//        }

        By searchField = By.name("q");
        By suggestions = By.xpath("//ul/li//div[@class='wM6W7d']/span");
        doSearch(searchField, suggestions, "Selenium automation", "python");
        //doSearch(searchField, suggestions, "Naveen automation Labs", "training");
        S_11_ElementUtil eleUtil = new S_11_ElementUtil(driver);
        eleUtil.doSearch(searchField, suggestions, "avasdfsfs", "test");
}
    public static void doSearch(By searchField, By suggestions, String searchKey, String matchValue) throws InterruptedException{
        driver.findElement(searchField).sendKeys("searchKey");
        Thread.sleep(3000);


        List<WebElement> suggList = driver.findElements(suggestions);
        System.out.println(suggList.size());

        for(WebElement e: suggList){
            String text = e.getText();
            System.out.println(text);
            if(text.contains("matchValue")){
                e.click();
                break;
            }
        }

    }
}

