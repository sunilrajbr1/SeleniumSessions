package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class S_36_DragAndDropConcept {
    static WebDriver driver;

    public static void main(String[] args) throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
        //drag and drop
        //element to element
        //build() method composites the multiple methods in the given order like a1(), a2(), a3().
                // This is good to use when multiple methods are there.
                // build() method does not performs, just builds in the same order.
        //perform() method performs the action even if one method or multiple methods with build() method
                //perform() can perform with build() (form selenium 4 even if multiple methods without build() method)
                // or without build even with just one method.
        // Interview question: build() vs perform(). Will below scenarios worly
        //.build()  => No, you are not including the perform() method.
        //.perform() => Yes, works
        //.build().perform()    => Yes, works

        //build() method returns Action interface(and this can be used to do action) not Actions class.

        //Difference between Actions and Action:
            //Actions is class used to perform the actions with the webelements on the page. moveToElement, dragAndDrop, click etc.,
            //Action is an interface. build() method returns Action (single or composite action) which can be  used later to perform.

        By sourceElement = By.id("draggable");
        By targetElement = By.id("droppable");


        Actions act = new Actions(driver);

        //Action is an interface. build() method returns Action interface.
//        Action dragAndDropAction = act.clickAndHold(driver.findElement(sourceElement))
//                .moveToElement(driver.findElement(targetElement))
//                .release().build();
//
//        dragAndDropAction.perform();

        act.dragAndDrop(driver.findElement(sourceElement), driver.findElement(targetElement));

    }
}
