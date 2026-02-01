package org.example.iq;

import java.io.InputStream;
import java.sql.Time;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PrintPrimeNumbers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter the number to print all the prime numbers before it :");
        int num = sc.nextInt();

        printPrimeNumbers(num);

        //using java stream api
       List<Integer> primeNums =  IntStream.rangeClosed(2, num)
                .filter(PrintPrimeNumbers::printPrimeNumberUsingStream)
               //.mapToObj(n -> (Integer)n)
                .boxed()
                        .toList();

        System.out.println("prime nums :"+ primeNums);
        System.out.println(" java 8 current end time : "+ System.currentTimeMillis());

    }

    private static void printPrimeNumbers(int num) {

        List<Integer> primeNumbers = new ArrayList<>();
        for (int i=1;i<=num;i++){

            if (isPrimeBySqrt(i)) {
                primeNumbers.add(i);
            }

            /*if(isPrimeByDivideByTwo(i)){
                primeNumbers.add(i);
            }*/

            /*if(isPrimeByEachNum(i)){
                primeNumbers.add(i);
            }*/
        }
        System.out.println("prime numbers before 100 : "+primeNumbers);
    }

    // checking square root of number is more efficient and optimized way
    public static boolean isPrimeBySqrt(int num){
        if (num <= 1){
            return false;
        }

        for (int i = 2; i <= Math.sqrt(num);i++){
            if (num % i == 0){
                return false;
            }
        }
        return true;
    }

    public static boolean isPrimeByDivideByTwo(int num){
        if (num <= 1){
            return false;
        }

        for (int i = 2; i <= num / 2;i++){
            if (num % i == 0){
                return false;
            }
        }

        return true;
    }

    public static boolean isPrimeByEachNum(int num){
        if (num <= 1){
            return false;
        }

        for (int i = 2; i <= num / 2;i++){
            if (num % i == 0){
                return false;
            }
        }

        return true;
    }

    public static boolean printPrimeNumberUsingStream(int num){
        return IntStream.rangeClosed(2, (int) Math.sqrt(num))
                .noneMatch(n -> num % n == 0);
    }
}
