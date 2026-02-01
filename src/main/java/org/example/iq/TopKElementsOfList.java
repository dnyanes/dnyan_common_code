package org.example.iq;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TopKElementsOfList {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,1,1,2,2,3,4);
        Integer topKElement = 2;

        List<Integer> topKElements = findFrequentRepeatedTopKElementsOfList(nums, topKElement);

        System.out.println("topKElements :"+topKElements);
    }

    private static List<Integer> findFrequentRepeatedTopKElementsOfList(List<Integer> nums, Integer topKElement) {

        return nums.stream()
                .collect(Collectors.groupingBy(Function.identity(),
                        Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(topKElement)
                .map(Map.Entry::getKey)
                .toList();
    }
}
