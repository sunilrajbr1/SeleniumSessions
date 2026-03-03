package SeleniumSession;


public class S_06_AmazonTest {
    public static void main(String[] args){
        S_05_BrowserUtil brUtil = new S_05_BrowserUtil();
        brUtil.initDriver("chrome");
        brUtil.launchURL("https://www.amazon.com");
        String title = brUtil.getPageTitle();
        if(title.contains("Amazon")){
            System.out.println("correct title");
        }
        else {
            System.out.println("incorrect title");
        }
        System.out.println(brUtil.getPageTitle());
        brUtil.quitBrowser();
    }
}