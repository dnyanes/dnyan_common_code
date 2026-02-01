package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DistinctUserCountBasedOnActive {

    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("X", true),
                new User("Y", true),
                new User("Z", false),
                new User("A", true),
                new User("X", true) // duplicate
        );

        //find distinct active users and sort them alphabetically

        List<String> list = users.stream()
                .filter(User::isActive)
                .map(User::getName)
                .distinct()
                .sorted()
                .toList();

        System.out.println("distinct users :"+list);

        // count the active and inactive users

        Map<Boolean, Long> booleanLongMap = users.stream()
                .collect(Collectors.groupingBy(User::isActive, Collectors.counting()));

        System.out.println("active user count :"+booleanLongMap.getOrDefault(true, 0L));
        System.out.println("inactive user count :"+booleanLongMap.getOrDefault(false, 0L));
    }
}
