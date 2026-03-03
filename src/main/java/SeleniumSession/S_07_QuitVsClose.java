package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class S_07_QuitVsClose {
    public static void main(String[] args){
        //quit() will close the browser and session will be closed and when you try to access driver like
        //driver.getTitle() after driver.quit() then NoSuchSessionException, session id is null will be received. Then, you will
        //have to set the driver again like driver = new ChromeDriver(). New session id will be created.

        //close() will also close the browser and session will be closed and when you try to access driver like
        //driver.getTitle() after driver.close() then NoSuchSessionException, invalid session id InvalidSessionException will be received. Then, you will
        //have to set the driver again like driver = new ChromeDriver(). New session id will be created.

        //Differnce between driver.quit() and driver.close()
        //quit() will close the browser and session id becomes null and when you try to access the driver
            // then you will get NoSuchSessionException
        //driver.quit() closes all windows and tabs associated with the WebDriver session.

        //close() will also close the browser and session becomes invalid and when you try to access the driver
            //then you will get InvalidSessionException
       // driver.close() method Closes only the current, focused window or tab.

        WebDriver driver = new ChromeDriver(); //session id - 123
        driver.get("https://www.google.com"); //session id - 123
        String title = driver.getTitle(); //session id - 123
        System.out.println(title);

        driver.quit(); //session id - 123
        //System.out.println(driver.getTitle()); // now, you will get NoSuchSession Exception.
        driver = new ChromeDriver(); // new session id - 456 will be created.

//        driver.close();//
//        System.out.println(driver.getTitle()); //now, you will get InvalidSessionId Exception.
//        driver = new ChromeDriver(); // new session id - 456 will be created
    }
}
