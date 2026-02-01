package org.example.java17features.record;

public class RecordDemoTest {

    public static void main(String[] args) {

        RecordDemo recordDemo = new RecordDemo("Dnyaneshwar","ds@gmail.com");

        System.out.println(recordDemo);

        System.out.println("name in lower case :"+recordDemo.getNameLower());

        System.out.println("static method call :"+RecordDemo.getNameUpper("ganesh"));

    }
}
