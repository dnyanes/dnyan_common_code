package org.example.stream;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {

    public static void main(String[] args) {

        String string = "JavaWorld";

        String reversedString = IntStream.range(0, string.length())
                .mapToObj(i -> string.charAt(string.length() - 1 - i))
                .map(String :: valueOf)
                .collect(Collectors.joining());

        System.out.println("reversed string =>"+reversedString);
    }
}
