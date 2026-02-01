package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AltDemoApp {
    public static void main(String[] args) {
        // System.out.println("Hello");

        //list1 = {5, 3, 9, 3, 1};
        //list2 = {4, 9, 1, 7};

        List<Integer> list1 = Arrays.asList(5, 3, 9, 3, 1);

        List<Integer> list2 = Arrays.asList(4, 9, 1, 7);

        List<Integer> combinedList = Stream.concat(list1.stream(), list2.stream()).toList();

        List<Integer> filteredList = combinedList.stream()
              .distinct()
              .toList();

        System.out.println(filteredList);

        Map<Integer, Integer> collect = combinedList.stream()
                .collect(Collectors.toMap(num -> num, val -> 1, Integer::sum));

        Map<Integer, Long> integerLongMap = combinedList.stream()
                .collect(Collectors.groupingBy(num -> num, Collectors.counting()));


        System.out.println("map :"+collect);
        System.out.println("long map :"+integerLongMap);

    }
}
