package org.example.iq;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupListOfStringsByLength {

    public static void main(String[] args) {
        List<String> list = List.of("Apple","Mango","banana","Strawberry","cherri");

        Map<Integer, List<String>> integerListMap = groupListOfStringsByLength(list);

        integerListMap.forEach((key, groups) -> System.out.println("Lengths "+key+" :"+groups));

        System.out.println("number of groups :"+integerListMap.size());
    }

    private static Map<Integer, List<String>> groupListOfStringsByLength(List<String> list) {
        return list.stream()
                .collect(Collectors.groupingBy(String::length));
    }
}
