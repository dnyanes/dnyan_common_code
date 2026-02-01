package org.example;

import org.w3c.dom.ls.LSOutput;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DemoMon {

    public static void main(String[] args) {
        System.out.println("Hello...");

        List<String> fruitList = List.of("Apple","Banana","Mango","Apple","Banana");

        fruitList.stream().distinct().forEach(fruit -> System.out.println("distinct fruit :"+fruit));

        List<String> fruitList1 = List.of("Apple","Banana","Mango","strawberry");
        List<String> fruitList2 = List.of("Apple","Orange","Mango","Pineapple","Banana");

        List<String> commonElementsFromLists = fruitList1
                .stream()
                .filter(fruitList2::contains)
                .toList();

        System.out.println("common fruits :"+commonElementsFromLists);

        //find occurrences of each character in a string
        String string = "aashwini";
        Map<Character, Long> occurrencesOfChars = string.chars()
                .mapToObj(ch -> (char)ch)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        //System.out.println("occurrences of each char : "+occurrencesOfChars);

        //Map<Character, Integer> occurancesOfCharsByMap =
                /*string.chars()
                        .mapToObj(ch -> (char) ch)
                        .collect(Collectors.toMap(Function.identity(), v -> 1, Integer::sum))
                        .forEach((key, value) -> System.out.println("char :" + key + " count :" + value));*/




    }
}
