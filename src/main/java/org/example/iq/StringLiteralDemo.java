package org.example.iq;

public class StringLiteralDemo {

    public static void main(String[] args) {
        String s1 = "James";
        StringBuilder s2 = new StringBuilder("James");
        StringBuffer s3 = new StringBuffer("James");

        System.out.println(s1 == s2.toString()); //false
        System.out.println(s1 == s3.toString()); //false

        System.out.println(s1 == s2.toString());
        //System.out.println(s2 == s3);  //compile time error

        System.out.println(1.0001 < 1.01);
    }
}
