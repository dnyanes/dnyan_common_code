package org.example;


import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class WDemoTest {



    public static void main(String[] args) {


        List<Product> products = List.of(
        new Product("Mobile", 10), new Product("Tablet", 20),
                new Product("Laptop", 30)
        );

        List<Product> list = products.stream()
                .sorted(Comparator.comparing(Product::getName
                )).toList();

        System.out.println("sorted products :"+list);

    }
}
