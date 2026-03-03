package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class S_28_SelectDropdownHandling {
    static WebDriver driver;
    public static void main(String[] args){
        //If the html tag <Select> is there for the dropdown then below solution will work.
        //Select class is there in Selenium. This will only work when <Select> html tag is there for dropdown.
        //If the dropdown does not have select tag then Select class in Selenium will not work, we will have to find
            //out other option.
        //Select select = new Select(driver.findElement(By.id("countryEle")));
            //Select class does not have default constructor, we have to pass the web element as input to the constructor.
        //Select class has majorly 3 methods:
            //selectByVisibleText("") => takes string input
            //selectByIndex() => takes int input
            //selectByValue() => takes string input. this will work if values attribute is available inside Select tag in dom.
            //getOptions() => will give list of all webelements inside the select class dropdown.
    driver = new ChromeDriver();
    driver.get("https://www.orangehrm.com/30-day-free-trial/");

    //Rough work
    //driver.findElement(By.id("Form_getForm_Country"));
//        By country = By.id("Form_getForm_Country");
//        WebElement countryEle = driver.findElement(country);
//
 //       Select select = new Select(countryEle);
//
//        select.selectByVisibleText("Brazil");
//        select.selectByIndex(5);
//        select.selectByValue("Belgium");

        //Generic method
        By country = By.id("Form_getForm_Country");
//        selectDropdownValueByVisibleText(country, "India");
//        selectDropdownValueByIndex(country, 5);
//        selectDropdownValueByValue(country, "Brazil");

        //select.getOptions()
       // List<WebElement> optionList = select.getOptions();
       // System.out.println(optionList.size());

        int count = getDropDownOptionsCount(country);
        System.out.println(count - 1);





    }

    public static int getDropDownOptionsCount(By locator){
        Select select = new Select(getElement(locator));
        return select.getOptions().size();
    }

    public static void selectDropdownValueByVisibleText(By locator, String visibleText){
        Select select = new Select(getElement(locator));
        select.selectByVisibleText(visibleText);
    }

    public static void selectDropdownValueByIndex(By locator, int index){
        Select select = new Select(getElement(locator));
        select.selectByIndex(index);
    }

    public static void selectDropdownValueByValue(By locator, String value){
        Select select = new Select(getElement(locator));
        select.selectByValue(value);
    }




    public static WebElement getElement(By locator){
        return driver.findElement(locator);
    }
}
