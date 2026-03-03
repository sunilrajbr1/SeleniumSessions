package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

public class S_32_XpathAxes {
    static WebDriver driver;
    public static void main(String[] args){
        //label[normalize-space()='No'] => if the label tag has many spaces in the text then use normalize-space()

        driver = new ChromeDriver();
        //driver.get("https://selectorshub.com/xpath-practice-page/");

        //driver.get("https://app.hubspot.com/login/");

        //1. Parent to Child xpaths:
            //parent to direct child only: use single slash => /
            //form[@class='Form__StyledForm-bnMSrt iGAKld']/div         +> Direct child only => 2 counts

            //parent to indirect and direct child: //slash => use double slash for direct and indirect
            //form[@class='Form__StyledForm-bnMSrt iGAKld']//input[@id='username']  => Direct + Indirect child => also called Descendant Child
            //form[@class='Form__StyledForm-bnMSrt iGAKld']/div//div    => Direct + Indirect child => 4 counts

        //2. Child to Parent xpaths:
            //Navigating from child to immediate parent: use => /.. or parent::parent tag (Ex:/parent::div)
                    //input[@id='username']/..   => Ok approach => immediate parent from child
                    //input[@id='username']/parent::div => Best approach => Backward traversing => immediate parent from child

        //3. Child to ancestor: Means Grand parent:
            //Navigating from child to ancestor
                //input[@id='username']/ancestor::form

        driver.get("https://selectorshub.com/xpath-practice-page/"); //Joe.Root is the starting point. Example

        //4. preceding-sibling: means kid2 going to kid 1.
            //Usecase: click checkbox next to Joe.Root username in the webtable
                //a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']
                //driver.findElement(By.xpath("//a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
            //Usecase: click checkbox next to Joe.Root username in the webtable
                //a[text()='Jasmine.Morgan']/parent::td/preceding-sibling::td/input[@type='checkbox']
                //driver.findElement(By.xpath("//a[text()='Jasmine.Morgan']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();

            //selectUser("Joe.Root");
            //selectUser("Jasmine.Morgan");

            //5. following-sibling: means kid2 to kid3 or kid4 or kid5 or all of them if you want to store the kid3, kid4, kid5 data in list of web elements:
//                List<WebElement> userDetails = driver.findElements(By.xpath("//a[text()='Joe.Root']/parent::td/following-sibling::td"));
//                for(WebElement e: userDetails){
//                    String text = e.getText();
//                    System.out.println(text);
//                }

                    System.out.println(getUserDetails("Joe.Root"));
                    System.out.println(getUserDetails("Jasmine.Morgan"));

             //6. following: (following element in the DOM: not following-sibling, just following keyword in the DOM)
                    //input[@id='input-email']/following::input[@id='input-password']

            //7.  preceding: (preceeding element in the DOM. not preceding-sibling, just preceding keyword in the DOM)
                    //input[@id='input-password']/preceding::input[@id='input-email']

            //8. Usecase: Which is good or better in performance in the below-
                    //100 elements are there in the DOM-
                        //input[@id='input-firstName'] ---> you got 20 elements with input keyword from 100 elements and find 1 unique element
                        //*[@id='input-firstName'] ---> search performed with 100 elements and find 1 unique element
                            //Answer:  //input[@id='input-firstName'] is good interms of performance wise


    }

        public static void selectUser(String username){
            driver.findElement(By.xpath("//a[text()='"+username+"']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
        }
        public static List<String> getUserDetails(String username){
            List<WebElement> userDetails = driver.findElements(By.xpath("//a[text()='"+username+"']/parent::td/following-sibling::td"));
            List<String> userDetailsList = new ArrayList<String>();
            for(WebElement e: userDetails){
                String text = e.getText();
                userDetailsList.add(text);
            }
            return userDetailsList;

        }

}
