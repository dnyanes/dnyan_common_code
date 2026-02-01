package org.example;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PrDemoApp{

    public static void main(String[] args) {

        String str="abbcccdddd";

        System.out.println("second highest re-occurred character from given string is :"+findTheSecondHighestReOccuredCharacter(str));

        String str1 = "TEST"; // output-"ES"

        System.out.println("remove repeated chars from string :"+ printStringAfterRemovedRepeatedChars(str1));


        // simple lambada expression to call functional interface method
        MyInterface obj = (a,b) -> a + b;

        // method reference
        MyInterface objRef = Integer::sum;
        System.out.println("res : "+objRef.add(10,20));

    }

    private static String printStringAfterRemovedRepeatedChars(String str1) {

        // IntStream chars = str1.chars();
        // Stream<Character> characterStream = chars.mapToObj(ch -> (char) ch);
       return str1.chars()
               .mapToObj(ch -> (char) ch)
               .collect(Collectors.groupingBy(ch -> ch, LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(map -> map.getValue() == 1)
                .map(Map.Entry::getKey)
                .map(String::valueOf)
                .collect(Collectors.joining());
    }

    private static Character findTheSecondHighestReOccuredCharacter(String str) {

        /*
        IntStream.range(0, str.length()) ---End Bound - Exclusive (end not included) --Iterating indices (0 to length-1)
        IntStream.rangeClosed(0, str.length() - 1) --End Bound - Inclusive (end included)  -- When you explicitly want to include the last number
         */
        return IntStream.range(0, str.length())
                .mapToObj(ch -> (char) str.charAt(ch))
                .collect(Collectors.toMap(ch -> ch, val -> 1, Integer::sum))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue((o1, o2) -> o2 - o1))
                //.sorted(Map.Entry.comparingByValue().reversed())
                .skip(1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }


}

interface MyInterface{

    abstract int add(int a, int b);
}
