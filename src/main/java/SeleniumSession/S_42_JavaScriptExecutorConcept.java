package SeleniumSession;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_42_JavaScriptExecutorConcept {
    static WebDriver driver;
    public static void main(String[] args) {
        //JavaScriptExecutor is a interface like WebDriver
        //Java -> JS Code -> JavaScriptExecutor(I) -- executeScript(JS method)
            //Interview Question:
            //we have to cast the driver to JavaScriptExecutor so that we can use js.executeScript() method.
            //and then there is no impact on the driver. driver is still pointed to WebDriver driver = new ChromeDriver();
            //What type of casting is this? : This is interface to interface casting.just like USMedical to UKMedical casting.
        //If we want to use the JavaScriptExecutor's executeScript method then we have convert driver to JavaScriptExecutor
        //like this: JavaScriptExecutor js = (JavaScriptExecutor)driver; //casting
        //js.executeScript() => this will execute on the browser

        //Interview Question: What are the different types of getting the title of the page
            //one is driver.getTitle()
            //other one is through JavaScriptExecutor, js.executeScript("return document.title")

        driver = new ChromeDriver();
        driver.get("https:naveenautomationlabs.com/opencart/index.php?route=account/login");

        //interface casting:
        JavascriptExecutor js = (JavascriptExecutor)driver; //casting
        String title = js.executeScript("return document.title").toString();
        System.out.println(title);

        String url = js.executeScript("return document.URL").toString();
        System.out.println(url);
    }
    public static String getTitle(){
        JavascriptExecutor js = (JavascriptExecutor)driver;
        String title = js.executeScript("return document.title").toString();
        return title;
    }

    public static String getUrl(){
        JavascriptExecutor js = (JavascriptExecutor)driver;
        String url = js.executeScript("return document.URL").toString();
        return url;
    }

}
