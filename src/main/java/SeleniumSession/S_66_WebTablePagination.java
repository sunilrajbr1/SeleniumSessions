package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_66_WebTablePagination {
    static WebDriver driver;
    public static void main(String[] args) throws InterruptedException {
        //Use Case 1: Select the country "Denmark" if available in first page itself

        driver = new ChromeDriver();
        driver.get("https://selectorshub.com/xpath-practice-page");
        Thread.sleep(5000);
        //Single Selection:
        //Use Case 1: Select the country "Denmark" if available in first page itself
        //Use Case 2: If country "Canada" is not there in page 1 and available in page 3, then select "Canada" in page 3
        //Use Case 3: If country "naveen" is not there in any page, print message pagination is over.
            // Hint, if you keep clickin next button, after the pagination is over then next button is disabled.

        //Multi Selection:
        //Use Case 4: Select country "India" available in all pages and stop it after the pagination is over which means next button is disabled.
            //Please watch video. Not covered here.


        //Single selection
        while(true){
            if(driver.findElements(By.xpath("//td[text()='Canada']")).size() > 0){
            selectCountry("Canada");
            break;
            }
            else{
                //Use Case 2: If country "Canada" is not there in page 1 and available in page 3, then select "Canada" in page 3
                //pagination logic:
                //click on next
                WebElement next = driver.findElement(By.linkText("Next"));
                if(next.getAttribute("class").contains("disabled")){ ////Use Case 3: If country "naveen" is not there in any page, print message pagination is over.
                    // Hint, if you keep clickin next button, after the pagination is over then next button is disabled.
                    System.out.println("Pagination is over... country is not found...");
                    break;
                }
                next.click();
                Thread.sleep(1000);
            }
        }


    }



    public static void selectCountry(String countryName){
        driver.findElement(By.xpath("//td[text()='"+countryName+"']/preceding-sibling::td/input[@type='checkbox']")).click();
    }

}
