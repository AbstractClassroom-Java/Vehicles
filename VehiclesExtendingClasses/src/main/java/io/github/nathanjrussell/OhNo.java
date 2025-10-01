package io.github.nathanjrussell;

public class OhNo extends Exception {
    public OhNo(String message) {
        //add code that sends notifications to cloudwatch
        //splunk
        //datadog
        System.out.println("I just reported the issue to DataDog");
        super(message);
    }


}
