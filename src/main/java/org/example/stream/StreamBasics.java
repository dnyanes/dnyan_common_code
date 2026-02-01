package org.example.stream;

import java.util.*;
import java.util.stream.Collectors;

public class StreamBasics {

    public static void main(String[] args) {

        MathOperations sumOperation = Integer::sum;
        MathOperations subtract = (a,b) -> a - b;
        MathOperations multiplication = (a,b) -> a * b;
        MathOperations division = (a,b) -> {
            return a % b;
        };
        System.out.println("sum =>"+sumOperation.operate(5,3));
        /*System.out.println("SUB =>"+subtract.operate(5,3));
        System.out.println("MUL =>"+multiplication.operate(5,3));
        System.out.println("DIV =>"+division.operate(5,2));*/

        List<String> words2 = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");

        List<String> dupList = words2.
                stream()
                .collect(Collectors.toMap(k -> k, v -> 1, (x, y) -> x + y))
                       // .collect(Collectors.toMap(k -> k, v -> 1, Integer::sum))
                                .entrySet()
                                        .stream()
                                                .filter( item -> item.getValue() > 1)
                                                        .map(Map.Entry::getKey)
                                                                .toList();

        System.out.println("dup elements in list =>"+dupList);

        System.out.println(words2.stream()
                .collect(Collectors.toMap(k -> k, v -> 1, Integer::sum))
                        .entrySet()
                .stream().filter(item -> item.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList()
        );

    }

}
