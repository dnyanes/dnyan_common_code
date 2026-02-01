package org.example.iq;

import java.util.Optional;

public class StringArrayPositionDemo {

    public static void main(String[] args) {
        String[] str = new String[5];

        str[2] = "this is a sample code.";

        Optional<String> empty = Optional.empty();

        System.out.println(empty);

        Optional<String> value = Optional.of(str[2]);
        System.out.println(value);
    }
}
