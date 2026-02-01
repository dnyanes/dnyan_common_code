package org.example;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class GroupAnagrams {

    public static void main(String[] args) {
        List<String> words = Arrays.asList("eat", "tea", "ate", "bat", "tab", "tan", "nat");

        LinkedHashMap<String, List<String>> stringListLinkedHashMap = words.stream()
                .collect(Collectors.groupingBy(word -> {
                    char[] charArray = word.toCharArray();
                    Arrays.sort(charArray);
                    return new String(charArray);
                }, LinkedHashMap::new, Collectors.toList()));

        System.out.println("anagram gruops are :"+stringListLinkedHashMap.values());
    }
}
