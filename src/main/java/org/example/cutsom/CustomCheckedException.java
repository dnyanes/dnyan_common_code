package org.example.cutsom;

public class CustomCheckedException extends Exception{

    public CustomCheckedException() {
        super("custom exception occurred");
    }

    //constructor with message
    public CustomCheckedException(String message) {
        super(message);
    }

    // constructor with a custom message and a cause
    public CustomCheckedException(String message, Throwable cause) {
        super(message, cause);
    }
     // constructor with cause
    public CustomCheckedException(Throwable cause) {
        super(cause);
    }

    public CustomCheckedException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
