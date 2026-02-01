package org.example.stream;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

public class Calculator {

    private Map<String, BiFunction<Double, Double, Double>> operations = new HashMap<>();

    public Calculator(){

        operations.put("add", Double::sum);
        operations.put("subtract", (a, b) -> a - b );
        operations.put("multiplication", (a, b) -> a * b);
        operations.put("division", (a, b) -> {
            if(b == 0) throw new ArithmeticException("Division by 0 is not allowed");
            return a / b;
        });
    }

    public double calculate(String operation, double a, double b){

        return operations.getOrDefault(operation, (x, y) -> {
            throw new UnsupportedOperationException("Operation not supported.");
        }).apply(a, b);
    }

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

       System.out.println("SUM =>"+calculator.calculate("add", 3, 5));

        System.out.println("SUBTRACT =>"+calculator.calculate("subtract", 5, 3));
    }
}
