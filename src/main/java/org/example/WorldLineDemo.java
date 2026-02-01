package org.example;

import java.util.stream.IntStream;

public class WorldLineDemo {
    
    public static boolean isPalindrome(String string){
        
        if (string == null){
            return false;
        }
        
        string = string.toLowerCase();
        return checkPalindrome(string,0, string.length()-1);
    }

    private static boolean checkPalindrome(String string,int start, int end) {

        if(start >= end){
            return true;
        }
        if(string.charAt(start) != string.charAt(end)){
            return false;
        }

        return checkPalindrome(string,start + 1, end - 1);
    }

    private static boolean checkPalindromeByStream(String string){

        if(string == null)
            return  false;

        String str = string.replaceAll("\\s+","").toLowerCase();

        return IntStream.range(0, str.length()/2)
                .allMatch(i -> str.charAt(i) == str.charAt(str.length()-1-i));
    }

    public static void main(String[] args) {
        //check given string is palindrome or not using recursion
        String str = "madam";
        
        boolean isPalindromeString = isPalindrome(str);
        System.out.println("given string is palindrome :"+isPalindromeString);

        boolean isPalindromeStringByStream = checkPalindromeByStream(str);
        System.out.println("given string is palindrome by stream :"+isPalindromeStringByStream);
        
    }
}
// What is thread locale
// how to create deadlock between two thread



//difference between CRUDRepository and JPARepository
//explain hierarchy of repositories
//creat two entities with oneToOne mapping





