package org.example;

class Student{
   int marks;
}

public class TestDemoMain {

    public static void main(String[] args) {

        String input ="792374779ab";

        if(input.length() < 10) throw new IllegalArgumentException("input is less digit");

        if(input.length() > 10) throw new IllegalArgumentException("input is more digit");

        System.out.println("input is :"+input);

        if (input.matches("^(?=.*[A-Za-z\\W]).*$")) throw new IllegalArgumentException("illegal input");


    }
}
