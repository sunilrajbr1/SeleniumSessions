package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_51_IframeHandling {
    public static void main(String[] args) throws InterruptedException {
        //Difference between frame and iframe:
        //there will be a frameSet in the page and multiple frames can be there inside frameset. multiple frames are associated in frameset in the page.
        //iframes itself individual. There will not be Frameset.

        //defaultContent() method is used to come out of the iframes to main page
            //Syntax: driver.switchTo().defaultContent();

        WebDriver driver = new ChromeDriver();

        //page
        driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
        Thread.sleep(3000);

        driver.findElement(By.xpath("//div[@id='imageTemplateContainer']")).click();
        Thread.sleep(3000);

        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));

        driver.findElement(By.id("RESULT_TextField-1")).sendKeys("Automation Testing");

        //need to come out of iframe, or come to main page
        driver.switchTo().defaultContent();

        //this element is on the page.
        String header = driver.findElement(By.cssSelector("h3.details__form-preview-title")).getText();
        System.out.println(header);

    }
}
