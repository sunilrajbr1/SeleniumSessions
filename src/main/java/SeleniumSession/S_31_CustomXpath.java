package SeleniumSession;

public class S_31_CustomXpath {
    public static void main(String[] args){
        //xpath: xpath means XML Path: HTML XML Path: Address of the element in the DOM.
        //DOM: HTML + XML

        //Two Types of Xpath
            //Absolute Xpath: We cant relay on Absolute Xpath because if the element position is changed tomorrow
                //then your absolute xpath. Lets say Login button today in /html/bod/div[2]/div/div/div/div[2]/form/input
                //if the position of Login button is slight moved to up or down then it will not work /html/bod/div[2]/div/div[2]/form/input.
                //Absolute Xpath starts with single slash. Above Example.
            //Relative(Custom) Xpath: Relative xpath's are attributes of the element : id, class, name, type, text etc.,
                //Relate Xpath will start with double slash.

        //Relative(Custom) Xpath's formula:

        //With single attribute xpath:
        //htmltag[@attr='value']
            //input[@id='input-email'] => it give unique element - 1 element
            //input[@name='email'] => it give unique element - 1 element
            //input[@type='text']   => not advised, it gives example 2 elements

        //With multiple attribute xpath:
        //htmltag[@attr1='value' and @attr2='value']
            //input[@id='input-email' and @name='email'] -- 1 element - unqiue
            //input[@id='input-email' and @name='email' and @type='text'] -- 1 element - unqiue
            //input[@id='input-email' and @name='email' and @type='text' and @placeholder='E-mail Address']-- 1 element - unqiue

            //or operator will also support in xpath but it will give multiple elements
            //input[@id='input-email' or @name='email'] -- multiple elements - example 3 elements

        //text(): text() is a function in xpath. And you have to full text of the element if not it will not find exact element.
            //htmltag[text()='value']
            //a[text()='Register']
            //h2[text()='Register']
            //label[text()='E-mail Address']

        //Interview question: how do you identify how many links or images or input text fields, links header available in the page:
            //a => gives all links in the current page.
            //img => gives all images in the current page.
            //input => gives all input tags of current page.
            //h1 => gives all headers of current page.
            //a[@href] => gives all links of href values in current page.
                //driver.findElement(By.xpath("//a")); => gives all links in the current page using By.xpath.
                //driver.findElement(By.tagName("a")); => gives all links in the current page using By.tagName.

        //contains(): contains with string we specify in long string
            // contains() method in xpath will be useful to search with partial text when lengthy text.
                // you can also use partial with xpath. but contains() method also does.
            // contains() method in xpath will be usefull when element is dynamically changing everytime.

            //htmltag[contains(@attr,'value')]
                //input[contains(@id,'input-firstname')]

            //htmltag[contains(@attr1,'value') and contains(@attr2,'value')]
                //input[contains(@id,'input-firstname') and contains(@placeholder,'First Name')]
                //input[contains(@id,'input-firstname') and @placeholder,'First Name')] => you can also write it like this.

                //input[@type='text' and contains(@id,'input-firstname') and @placeholder,'First Name')]

            //contains() method with text() method:
                //htmltag[contains(text(),'value')]
                //h1[contains(text(),'Register')]
                //p[contains(text(), 'shop faster')]

            //Important interview question: Dynamic IDs/attributes with contains, if it is element is changing dynamically last few words/numbers.
            //Example 1: ID values changing in the DOM. but some text in ID is same.
                //<input "id=firstname_123">
                //<input "id=firstname_124">
                //<input "id=firstname_125">
                //input[contains(@id,'firstname_')] => answer.
            //Example 2: Dynamic values changing in the DOM. transaction id number is changing but text remains same.
                //<span "type=text"  your transaction id is 1234  /span>
                //By mesg = By.xpath(//span[contains(text(),'your transaction id is')))]) => answer

            //contains() with attribute and no contains with text:
                //htmltag[contains(@attr,'value') and text()='value')]
                    //a[contains(@href,'/wishlist) and text()='Wish List']

            //contains() with attribute and contains() with text:
                //htmltag[contains(@attr,'value') and contains(text(),value)]
                    //a[contains(@href,'/wishList') and contains(text(),'Wish List')]

            //starts-with(): starts with string we specify
                //htmltag[starts-with(@attr,'value')]
                    //input[starts-with(@id,'First')] => if the id of that web element is "First Name" text field.
                    //h1[starts-with(text(),'Register')] => if the text starts with "Register Account"

        //class
            //Only one class name should be used it will give InvalidSelectorException: Compound class names not permitted.
                //With className, we should use only one className. If we are using xpath then we can use if multiple class names are there.
            //driver.findElement(By.className("form-control private-form_control login-email")).sendKeys("test@gmail.com");
                //in the above example three classes are there with spaces ""form-control private-form_control login-email"
                    //so, it will give InvalidSelectorException: Compound class names not permitted. If multiple classes are there
                    //then we have to use different xpaths like id, name, contains(), text() whatever is feasible.

            //valid: valid if your are using xpath even with multiple class names.
                //driver.findElement(By.xpath("//input[@class='form-control private-form_control login-email']")).sendKeys("test@gmail.com");

            //valid: valid with xpath and contains function even with multiple class, and should use the unique class in that multiple class names.
                //driver.findElement(By.xpath(contains,'login-email')]")).sendKeys("test@gmail.com");

            //valid: valid with className if only one class is there.
                //driver.findElement(By.className("login-email")).sendKeys("test@gmail.com");


            //InvalidSelectorException Vs NoSuchElementException:
                //InvalidSelectorException will get when syntax is wrong and passing text or clicking.
                    // Ex: driver.findElement(By.xpath("//input[@@@@@@, test,]").sendKeys("test@gmail.com").
                //NoSuchElementException will get when xpath is wrong and passing text or clicking.
                    // Ex: driver.findElement(By.xpath("//input[@id="username11")).sendKeys("test@gmail.com").

        //indexing: with number or position() function or last() function
            //  (//a[text()='Forgotten Password'])[2]

            //  (//input[@class='form-control'])[1]
            //  (//input[@class='form-control'])[position()=1]
            //  (//input[@class='form-control'])[position()=last()]

            //  (//input[@class='form-control'])[last()]
            //  (//input[@class='form-control'])[last()-1]









    }
}
