package SeleniumSession;

public class S_53_WaitConcept {
    public static void main(String[] args){
        //Script ------Sync (wait) ----------> app(browser)

        //wait
            // 1. static wait : Thread.sleep(10000);  => Java wait
                //if you put 10 seconds wait with static then if element comes in 2 seconds,
                     // then still it waits for 8 more seconds, total wait is 10 seconds
                //10 secs -> 2 secs : 10 secs
                //10 secs -> 15 secs : 10 secs total wait time only. NoSuchElementException.

            // 2. dynamic wait :
                //if you put 10 seconds wait with dynamic wait then if element is visible in 2 seconds,
                    // then it ignores 8 more seconds.
                //10 secs: 2 secs : 2 secs only. ignores 8 more seconds.
                //10 secs: 0 sec : 0 sec
                //10 secs: 10 secs: 10 secs
                //10 secs: 15 secs: NoSuchElementException
                //10 secs: 13 secs: 13 secs
                //15 secs: 13 secs: 13 secs

                //There are two types of dynamic waits in selenium:
                    //2.1: Implicit Wait
                    //2.2: Explicit Wait
                        //There are two types of Explicit wait:
                        //2.2.a: WebDriverWait
                        //2.2.b: FluentWait
    }
}
