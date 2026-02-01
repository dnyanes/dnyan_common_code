package org.example.cutsom;

public class CustomUncheckedExceptionDemo {

    public static void validateInput(int number) {

        if(number < 0){
            throw new CustomUncheckedException("number must be non-negative.");
        }

        System.out.println("valid number =>"+number);
    }

    public static void main(String[] args) {
        try {
            validateInput(-3);
        } catch (CustomUncheckedException e) {
            System.out.println("caught exception =>"+e.getMessage());
        }
    }
}
