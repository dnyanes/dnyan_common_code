package org.example.stream;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class FindKeyForLargestValue {

    public static void main(String[] args) {

        Map<String,Integer> map = Map.of("abc",20, "xyz", 30, "pqr",10, "uvw",60);

        System.out.println("map =>"+map);

        // Find key with largest value
        String maxKey = Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey();

        System.out.println("keyss===> "+Collections.max(map.entrySet(),Comparator.comparing(Map.Entry::getValue)).getKey());

        System.out.println("Key with largest value: " + maxKey);

        String key = map.entrySet()
                .stream()
                .max(Comparator.comparing(Map.Entry::getValue))
                .orElseThrow().getKey();
        System.out.println("key by my logic =>"+key);

        /*String keyOfLargestVal = map.entrySet()
                .stream()
                .max((o1, o2) -> o1.getValue() - o2.getValue())
                .map(Map.Entry::getKey).orElse(null);*/

        String keyOfLargestVal = map.entrySet()
                .stream()
                .max(Comparator.comparingInt(Map.Entry::getValue))
                .map(Map.Entry::getKey).orElse(null);
        System.out.println("keyOfLargestVal =>"+keyOfLargestVal);



        List<Integer> integers = List.of(20, 30 ,50, 10);

        System.out.println("max of integers =>"+integers.stream().min(Comparator.comparingInt(o -> o)).orElse(null));

    }
}
