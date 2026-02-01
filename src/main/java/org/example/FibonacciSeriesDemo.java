package org.example;

import java.util.stream.Stream;

public class FibonacciSeriesDemo {

    public static void main(String[] args) {

        Stream.iterate(new int[]{0,1}, f -> new int[]{f[1],f[0]+f[1]})
                .limit(10)
                .map(f -> f[0])
                .forEach(i -> System.out.print(i+" "));

        printFibonacciSeries();
    }

    private static void printFibonacciSeries() {

        int first = 0;
        int second = 1;

        for (int j = 0; j < 10; j++) {

            System.out.print(first+" ");
           int next = first+second;
           first = second;
           second = next;
        }
    }
}
