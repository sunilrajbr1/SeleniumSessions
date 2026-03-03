package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.stream.Collectors;

public class S_64_ClassicCRMStreams {
    //Use Case: Get the list of headers using streams, map function and with collect() method, then with Collector class to List
    static WebDriver driver;
    public static void main(String[] args){
        driver = new ChromeDriver();

//        List<WebElement> headerList = driver.findElements(By.cssSelector("section#details h3"));
//        headerList.stream().forEach(e -> System.out.println(e.getText()));

        By headers = By.cssSelector("section#details h3");
        printHeaderList(headers);

        if(getHeaderList(headers).contains("Reports")){
            System.out.println("PASS");
        }


    }

    public static List<String> getHeaderList(By locator){
        //return List<String>
        List<WebElement> headerList = driver.findElements(locator);
        //map transforms one type to other type.
            // Below example transforms e (web element) to getText() (string) and then with collect method, collect
                //getText()(string) to List.
        return headerList.stream().map(e -> e.getText()).collect(Collectors.toList());
    }

    public static void printHeaderList(By locator){
        List<WebElement> headerList = driver.findElements(locator);
        headerList.stream().forEach(e -> System.out.println(e.getText()));
    }
}
