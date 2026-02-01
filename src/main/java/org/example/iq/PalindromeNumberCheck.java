package org.example.iq;

import java.util.Scanner;
import java.util.stream.IntStream;

public class PalindromeNumberCheck {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num :");
        int num = sc.nextInt();

        //boolean isPalindromeNumber = checkPalindromeNumber(num);

        boolean isPalindromeNumber = checkPalindromeNumberUsingStream(num);
        if (isPalindromeNumber){
            System.out.println("given num is palindrome!!");
        }else {
            System.out.println("given num is not a palindrome!!");
        }
    }

    private static boolean checkPalindromeNumber(int num) {

        int originalNum = num;
        int reverseNum = 0;

        while (num > 0){
            int lastDigit = num % 10;
            reverseNum = reverseNum * 10 + lastDigit;
            num = num/10;
        }
        return originalNum == reverseNum;
    }

    private static boolean checkPalindromeNumberUsingStream(int num){

        int reversed = IntStream.iterate(num, i -> i >0, i -> i/10)
                .map(i -> i % 10)
                .reduce(0, (rev,digit) -> rev*10+digit);

        return num == reversed;
    }
}
