package org.example;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindMissingNumberFromArray {
    public static void main(String[] args) {
        int[] intArr = {8,2,4,5,3,7,1};

        int n = intArr.length+1;

        //Integer expSum = n*(n+1)/2;
        Integer expSum = IntStream.rangeClosed(1,n).sum();

        Integer actualSum = IntStream.of(intArr).sum();

        int missingNum = expSum - actualSum;

        //System.out.println("missing num is :"+missingNum);


        int missingNumber = IntStream.rangeClosed(1,n)
                        .filter(num -> IntStream.of(intArr).noneMatch(x -> x==num))
                                .findFirst()
                                        .orElse(-1);

        System.out.println("Missing number is: " + missingNumber);

        //find multiple missing nums from an array

        int[] arr = {8, 2, 4, 5, 3, 7};
        int l = arr.length+2;
        List<Integer> missingNums = IntStream.rangeClosed(1, l)
                .filter(num -> IntStream.of(arr).noneMatch(x -> x == num))
                .mapToObj(integer -> (Integer) integer)
                .toList();
        //System.out.println("missing nums :"+missingNums);

        //using set

        Set<Integer> nums = Arrays.stream(arr).boxed().collect(Collectors.toSet());

        Set<Integer> integerSet = IntStream.rangeClosed(1, n)
                .filter(num -> !nums.contains(num))
                .boxed()
                .collect(Collectors.toSet());

        System.out.println("missing nums :"+integerSet);

        //if we don't know the max number from array and array is unsorted and duplicates then

        int[] arr1 = {1, 2, 2, 4, 5, 7, 8};
        int len = Arrays.stream(arr1).max().orElse(0);

        Set<Integer> distinctNums = IntStream.of(arr1).boxed().collect(Collectors.toSet());

        Set<Integer> integerSet1 = IntStream.rangeClosed(1, len)
                .filter(num -> !distinctNums.contains(num))
                .boxed()
                .collect(Collectors.toSet());

        System.out.println("missing nums :"+integerSet1);

    }
}
