package org.example.iq;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CumulativeSum {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4);

        List<Integer> cumSumOfEach = cumulativeSum(nums);

        System.out.println(cumSumOfEach);
    }

    private static List<Integer> cumulativeSum(List<Integer> nums) {
        List<Integer> cumSumOfEach = new ArrayList<>();
        int first = 0;
        /*for (int i = 0; i < nums.size(); i++) {
            second = nums.get(i);
            int next = first + second;
            first = next;
            cumSumOfEach.add(next);
        }*/
        for (Integer num : nums) {
            first = first + num;
            cumSumOfEach.add(first);
        }
        return cumSumOfEach;
    }

}
