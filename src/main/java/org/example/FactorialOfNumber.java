package org.example;

import java.util.stream.IntStream;

public class FactorialOfNumber {



    public static int factorialOfNumber(int num) {

        if (num == 0 || num ==1){
            return num;
        }

        return num * factorialOfNumber(num-1);
    }

    public static void main(String[] args) {
        int num = 10;

        //int factorial = factorialOfNumber(num);

        int factorial = factorialOfNumberByStream(num);

        System.out.printf("factorial of %s is %s%n", num, factorial);
    }

    private static int factorialOfNumberByStream(int num) {

        return IntStream.rangeClosed(1,num)
                .reduce(1,(a,b) ->a*b);
    }
}
