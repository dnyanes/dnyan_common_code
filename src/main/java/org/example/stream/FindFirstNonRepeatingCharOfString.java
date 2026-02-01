package org.example.stream;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindFirstNonRepeatingCharOfString {
    public static void main(String[] args) {
        String string = "aayush";


        System.out.println("char stream =>"+string.chars());
        System.out.println("char IntStream =>"+ IntStream.range(0, string.length())
                .mapToObj(ch -> string.charAt(string.length() -ch -1))
                .map(String ::valueOf)
                .collect(Collectors.joining()));

        Character firstNonRepeating = string.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                //.collect(Collectors.groupingBy(ch -> ch, LinkedHashMap::new, Collectors.counting()))---both are same
                .entrySet()
                .stream()
                .filter(entrySet ->entrySet.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println("first non repeating character is =>"+firstNonRepeating);

        String str = "aayush";

        Character firstNonRepeating1 = str.chars()   // IntStream of code points
                .mapToObj(c -> (char) c)               // convert to Character
                .collect(Collectors.groupingBy(
                        Function.identity(),               // group by character //“Group by the element itself” (i.e., each character is its own key)
                        LinkedHashMap::new,                // preserve insertion order
                        Collectors.counting()              // count occurrences
                ))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)        // only non-repeating
                .map(Map.Entry::getKey)                // extract character
                .findFirst()
                .orElse(null);

        System.out.println("First non-repeating character: " + firstNonRepeating1);

    }
}
