package org.example;

import java.util.stream.Collectors;

public class CountFrequencyOfChars {

    public static void main(String[] args) {

        String str = "HelloWorld";

        str.chars()
                .mapToObj(ch ->(char) ch)
                .collect(Collectors.groupingBy(ch ->ch, Collectors.counting()))
                .forEach((k,v) -> System.out.println("char : "+k+" occurrences : "+v));
    }
}
