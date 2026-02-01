package org.example;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String str = "JavaWorld";

        /*String reverseString = IntStream.range(0,str.length())
                .mapToObj(i -> str.charAt(str.length()-1-i))
                        .map(String::valueOf)
                                .collect(Collectors.joining());
        System.out.println("reverseString :"+reverseString);*/

        /*Map<String,Integer> map = Map.of("abc",20, "xyz", 30, "pqr",10, "uvw",60);

        String keyOfLargestValue = map.entrySet()
                .stream()
                .max(Comparator.comparingInt(Map.Entry ::getValue))
                .map(Map.Entry :: getKey)
                .orElse(null);

        System.out.println("Key of largest value :"+keyOfLargestValue);*/

        String name = "aashwini";

        /*Character firstNonRepeatingChar = name.chars()
                .mapToObj(ch -> (char)ch)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entrySet -> entrySet.getValue() ==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        System.out.println("first non-repeating char is :"+firstNonRepeatingChar);*/

        Map<Character, Long> frequencyOfChars = name.chars()
                .mapToObj(ch -> (char)ch)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println("frequency of each char :"+frequencyOfChars);

        List<String> fruitList = List.of("Apple","Mango","Banana","Orange","Apple","Banana");

        List<String> duplicateItemList = fruitList.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entrySet ->entrySet.getValue() >1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println("duplicate item list :"+duplicateItemList);


    }
}