package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class S_65_SauceLabsStreams {
    //Use case: print the maximum and minumum price of the clothes using saucedemo.com website
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/v1/index.html");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        List<WebElement> prices = driver.findElements(By.cssSelector("div.inventory_item_price"));
        prices.stream().forEach(e -> System.out.println(e.getText()));

        System.out.println("**********************************");

        List<Double> prices_desc_sorted = prices.stream().map(e -> Double.parseDouble(e.getText().substring(1)))
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList()); //it collects all the prices of items in revese order (descending order like $29.99, $49.99, $15.54, $7.99)

        System.out.println(prices_desc_sorted);

        System.out.println("Max price: " + prices_desc_sorted.get(0)); //prints max price $49.99
        System.out.println("Min price: " + prices_desc_sorted.get(prices_desc_sorted.size() - 1)); //prints min price $7.99

        System.out.println("**********************************************");

        //Use case 2: print the first price in the list with findFirst().get() methods in streams

        double firstPrice = prices.stream().map(e -> Double.parseDouble(e.getText().substring(1)))
                .findFirst().get();
        System.out.println(firstPrice);

    }
}
