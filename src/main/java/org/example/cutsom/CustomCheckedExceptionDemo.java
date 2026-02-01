package org.example.cutsom;

public class CustomCheckedExceptionDemo {

    public static void validateInput(int number) throws CustomCheckedException {

        if(number < 0){
            throw new CustomCheckedException("number must be non-negative.");
        }

        System.out.println("valid number =>"+number);
    }

    public static void main(String[] args) {
        try {
            validateInput(-3);
        } catch (CustomCheckedException e) {
            System.out.println("caught exception =>"+e.getMessage());
        }
    }
}
