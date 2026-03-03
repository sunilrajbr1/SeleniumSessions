package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class S_21_TotalImages {
    //Single Element => FindElement => return type is WebElement
    //Multiple Element => FindElements => return type is WebElements

    //total images

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://flipkart.com");
//        List<WebElement> imgList = driver.findElements(By.tagName("img"));
//        int imageCount = imgList.size();
//        System.out.println("Total Images ==> " + imageCount);
//
//        for(WebElement e : imgList){
//           String srcValue =  e.getAttribute("src");
//            System.out.println(srcValue);
//        }

        //capture all the links
        //print the link text and href values

        List<WebElement> linksList = driver.findElements(By.tagName("a"));
        System.out.println("total links ==> " + linksList.size());

        for(WebElement e : linksList){
            String text = e.getText();
            String hrefVal = e.getAttribute("href");
            System.out.println(text + " : " + hrefVal);
        }
    }
}
