package org.example.iq;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

public class AnagramGroups {

    public static void main(String[] args) {

        List<String> strings = Arrays.asList("eat","tea", "ate","tan","nat","bat");

        List<List<String>> anagramGroupList = createAnagramsStringGroup(strings);
        System.out.println(anagramGroupList);
    }

    private static List<List<String>> createAnagramsStringGroup(List<String> strings) {

        /*LinkedHashMap<String, List<String>> stringListLinkedHashMap = strings
                .stream()
                .collect(Collectors.groupingBy(str -> sortedStringKey(str),
                        () -> new LinkedHashMap<>(),
                        Collectors.toList()));*/
        LinkedHashMap<String, List<String>> stringListLinkedHashMap = strings
                .stream()
                .collect(Collectors.groupingBy(AnagramGroups::sortedStringKey,
                        LinkedHashMap::new,
                        Collectors.toList()));

        System.out.println("values :"+stringListLinkedHashMap.values());
        return new ArrayList<>(stringListLinkedHashMap.values());
    }

    private static String sortedStringKey(String str) {

        char[] charArray = str.toCharArray();

        Arrays.sort(charArray);

        return new String(charArray);
    }
}
