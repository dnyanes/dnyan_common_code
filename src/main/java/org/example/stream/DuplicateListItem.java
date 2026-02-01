package org.example.stream;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateListItem {

    public static void main(String[] args) {

        List<String> fruitList = List.of("Apple","Mango","Banana","Orange","Apple","Banana");

        System.out.println("original list :"+fruitList);


        System.out.println("grouping => "+fruitList.stream()
                .collect(Collectors.groupingBy(e -> e, Collectors.counting()))
                .entrySet().stream()
                .filter(item -> item.getValue() > 1)
                .map(Map.Entry :: getKey)
                .toList());

        Set<String> dupFruits = fruitList.stream()
                .collect(Collectors.groupingBy(e -> e, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry :: getKey)
                .collect(Collectors.toSet());

        System.out.println("dup elements from list :"+dupFruits);

        Set<String> seen = new HashSet<>();

        Set<String> duplicates = fruitList.stream()
                .filter(item -> !seen.add(item))
                .collect(Collectors.toSet());
        System.out.println("duplicates =>"+duplicates);
    }
}
