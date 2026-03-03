package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class S_30_DropDownHandleWithoutSelectClass {

   //Use case: Return all texts inside the dropdown without using Select class
        // Get all options without select options
            //select a country "India"
    static WebDriver driver;
    public static void main(String[] args) {

        driver = new ChromeDriver();
        driver.get("https://www.orangehrm.com/30-day-free-trial/");

        By countryOptions = By.xpath("//select[@id='Form_getForm_Country']/option");

        //Rough Work
//        List<WebElement> optionList = driver.findElements(countryOptions);
//        System.out.println(optionList.size());
//        for(WebElement e : optionList){
//            String text = e.getText();
//            System.out.println(text);
//            if(text.equals("India")){
//                e.click();
//                break;
//            }
//        }
        selectDropDownValue(countryOptions, "Brazil");

    }

    public static WebElement getElements(By locator){
        return driver.findElement(locator);
    }


    public static void selectDropDownValue(By locator, String value){
        List<WebElement> optionsList = driver.findElements(locator);
        System.out.println(optionsList.size());
        for(WebElement e : optionsList){
            String text = e.getText();
            System.out.println(text);
            if(text.equals(value)){
                e.click();
                break;
            }
        }

    }
}
