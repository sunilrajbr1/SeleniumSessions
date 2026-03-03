package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class S_63_FlipkartStreams {
    public static void main(String[] args){
        //Use case: Get all the links of the webpage, not the blank text or links using streams with java

            //Stream was introduced in Java 8, the Stream API is used to process collections of objects. A stream in Java
                // is a sequence of objects that supports various methods that can be pipelined to produce the desired result.
            //Use of Stream in Java
                //The uses of Stream in Java are mentioned below:
                    //Stream API is a way to express and process collections of objects.
                    //Enable us to perform operations like filtering, mapping, reducing and sorting.
            //Syntax
                //Stream<T> stream;
                //Here, T is either a class, object or data type depending upon the declaration.
            //Syntax with Streams for each loop: linkList.stream().forEach(e -> System.out.println(e.getText()))
            //Syntax with Streams for filter and for each loop: linkList.stream().filter(e -> !e.getText().isEmpty()).forEach(e -> e.getText());

            //Problems with Streams:
                //Use with limited date. Streams takes time to execute as compare to for loop or for each loop.
                //Difficult to debug the code if any failure. Because, Streams are like one line code. we cant apply break with if else in for loop.

            //Advantage with Streams:
                //You can apply n number of filters.
                //less code

        //Important Intermediate Operations
        //There are a few Intermediate Operations mentioned below:
        //
        //1. map(): The map method is used to return a stream consisting of the results of applying the given function to the elements of this stream.
        //
        //Syntax:
        //
        //<R> Stream<R> map(Function<? super T, ? extends R> mapper)
        //
        //2. filter(): The filter method is used to select elements as per the Predicate passed as an argument.
        //
        //Syntax:
        //
        //Stream<T> filter(Predicate<? super T> predicate)
        //
        //3. sorted(): The sorted method is used to sort the stream.
        //
        //Syntax:
        //
        //Stream<T> sorted()
        //Stream<T> sorted(Comparator<? super T> comparator)
        //
        //4. flatMap(): The flatMap operation in Java Streams is used to flatten a stream of collections into a single stream of elements.
        //
        //Syntax:
        //
        //<R> Stream<R> flatMap(Function<? super T, ? extends Stream<? extends R>> mapper)
        //
        //5. distinct(): Removes duplicate elements. It returns a stream consisting of the distinct elements (according to Object.equals(Object)).
        //
        //Syntax:
        //
        //Stream<T> distinct()
        //
        //6. peek(): Performs an action on each element without modifying the stream. It returns a stream consisting of the elements of this stream, additionally performing the provided action on each element as elements are consumed from the resulting stream.
        //
        //Syntax:
        //
        //Stream<T> peek(Consumer<? super T> action)

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        List<WebElement> linkList = driver.findElements(By.tagName("a"));

        //1. linkList.stream().forEach(e -> System.out.println(e.getText()));
        linkList.stream().filter(e -> !e.getText().isEmpty()).forEach(e -> e.getText());

        //2. Printing only the link text that starts with "Flipkart". First filter get all non empty links, filter again
            //to get all the links starts with "Flipkart" and then print it.
        linkList.stream().filter(e -> !e.getText().isEmpty()).filter(e -> e.getText().startsWith("Flipkart")).forEach(e -> e.getText());

        //3. Instead of printing and add them in the list and then print the added list

        List<String> flipkartList = new ArrayList<String>();
//        linkList
//                .stream()
//                .filter(e -> !e.getText().isEmpty())
//                .filter(e -> e.getText().startsWith("Flipkart"))
//                .forEach(e -> flipkartList.add(e.getText()));
//        System.out.println(flipkartList);

        //4. Now, collect all the list of web elements with collect() method and with Collectors class, add to List

        List<String> flipkartElementList = new ArrayList<String>();
        linkList
                .stream()
                .filter(e -> !e.getText().isEmpty())
                .filter(e -> e.getText().startsWith("Flipkart"))
                .collect(Collectors.toList());

    }
}
