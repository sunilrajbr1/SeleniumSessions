package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class S_29_SelectDropDownAllOptions {

    //Use case: Create rough work and generic method for printing all dropdown list texts for single country and multiple countries

    static WebDriver driver;
    public static void main(String[] args){
        //dropdown -- html tag : <select>
        //use Select class in Selenium
        //select - option

        driver = new ChromeDriver();
        driver.get("https://www.orangehrm.com/30-day-free-trial/");

       // Rough work:
//        Select select = new Select(driver.findElement(By.id("Form_getForm_Country")));
//        List<WebElement> optionsList = select.getOptions();
//        List<String> optionsTextList = new ArrayList<>();
//        for(WebElement e : optionsList){
//            String text = e.getText();
//            optionsTextList.add(text);
//        }

        //Generic methods
        By country = By.id("Form_getForm_Country");

        //Single country
        if(getDropDownOptionsTextList(country).contains("India")){
            System.out.println("Pass");
        }

        List<String> expectedCountryList = Arrays.asList("India", "Brazil", "Austria");
        if(getDropDownOptionsTextList(country).containsAll(expectedCountryList)){
            System.out.println("PASS");
        }



    }
    public static WebElement getElement(By locator){
        return driver.findElement(locator);
    }
    public static List<String> getDropDownOptionsTextList(By locator){
        Select select = new Select(getElement(locator));
        List<WebElement> optionsList = select.getOptions();
        System.out.println(optionsList.size());
        List<String> optionsTextList = new ArrayList<>();
        for(WebElement e : optionsList){
            String text = e.getText();
            optionsTextList.add(text);
        }
        return optionsTextList;
    }
}
