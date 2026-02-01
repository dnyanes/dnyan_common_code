package org.example;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class CommonElementsFromTwoList {

    public static void main(String[] args) {

        List<String> list1 = Arrays.asList("Java", "Python", "C#", "Go");
        List<String> list2 = Arrays.asList("Python", "Go", "Rust", "Swift");

        Set<String> set2 = new LinkedHashSet<>(list2);

        List<String> list = list1.stream()
                //.filter(str -> set2.contains(str))
                .filter(set2::contains)
                .toList();

        System.out.println("common elements :"+list);
    }
}
