package org.example.java17features.switchstmt;

public class SecondSwitchDemo {

    public static String formatter(Object object){

        return switch (object){
            case Integer i -> "Integer :"+i;
            case  String s -> "String :"+s;
            case null -> "object value as null";
            default -> "Unknown Value";
        };
    }

    public static String classifyNumber(Number number){
        return switch (number){
            case Integer i -> i%2 == 0 ? "Even Number" : "Odd Number";
            case Double d -> d > 0 ? "Positive Number" : "Negative Number";
            default -> "Unknown Number";
        };
    }

    public static void main(String[] args) {
        System.out.println("formatter :"+formatter("Hello"));
        System.out.println("Number classified as :"+classifyNumber(-10.0));
    }


}
