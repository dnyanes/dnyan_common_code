package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class ConsecutiveEvenSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        while (true) {
            int num = sc.nextInt();
            if (num < 0) break; // stop reading on negative number
            list.add(num);
        }

        // Convert ArrayList to array
        int[] arr = list.stream().mapToInt(i -> i).toArray();

        int result = processArray(arr);
        System.out.println(result);
    }

    public static int processArray(int[] arr) {
        int count = 0;
        int sum = 0;
        boolean inSequence = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) { // even number
                sum += arr[i];
                inSequence = true;
            } else { // odd number ends the current sequence
                if (inSequence && sum >= 20) {
                    count++;
                }
                sum = 0;
                inSequence = false;
            }
        }

        // check the last sequence if array ended with even numbers
        if (inSequence && sum >= 20) {
            count++;
        }

        return count;
    }
}
