package org.example;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesFromAnArray {

    public static void main(String[] args) {
        String[] colors = {"Red", "Blue", "Red", "Green", "Blue"};

        String[] array = Arrays.stream(colors)
                .distinct()
                .toArray(size -> new String[size]);

        //System.out.println("array : "+Arrays.toString(array));

        int[] nums = {5, 10, 5, 20, 10};

        int[] array1 = Arrays.stream(nums)
                .distinct()
                .toArray();

        //System.out.println("array : "+Arrays.toString(array1));

        Integer[] numbers = {1, 2, 3, 2, 1, 4, 5, 4};

        Set<Integer> arraySet = new LinkedHashSet<>(Arrays.asList(numbers));

        Integer[] array2 = arraySet.toArray(new Integer[0]);

        System.out.println("array : "+Arrays.toString(array2));
    }
}
