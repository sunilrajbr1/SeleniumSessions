package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_46_FileUploadPopUp {
    //this solution will work only when "type" = "file" attribute and value there in html dom, otherwise it will not work.
        //We have to tell our devs to keep "type"="file". This is mandatory
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://cgi-lib.berkeley.edu/ex/fup.html");

        WebElement chooseFile = driver.findElement(By.name("upfile"));
        chooseFile.sendKeys("/Users/sunil/Documents/naveen.html");

    }
}
