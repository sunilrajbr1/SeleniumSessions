package SeleniumSession;

public class S_04_BrowserException extends RuntimeException{
    //Java concept Creating custom class S_04_BrowserException class extending RuntimeException class
    //Creating class constructor and then calling parent class (RuntimeException) constructor

    public S_04_BrowserException(String mesg){
        super(mesg);
    }
}
