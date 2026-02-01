package org.example.java17features.switchstmt;

import org.example.java17features.sealedclasses.Rectangle;

public class GuardedPatternsInSwitch {

    public static void guardedPatternDemo(Object object){

        switch (object){
            case String s when s.length() > 5 -> System.out.println("Long string :"+s);
            case  String s -> System.out.println("Short string :"+s);
            default -> System.out.println("Invalid String");
        }
    }

    public static void guardedPattern(Rectangle rectangle){
        switch (rectangle){
            case Rectangle r when rectangle.getWidth() <10 -> System.out.println("Width of rectangle :"+rectangle.getWidth());
            case Rectangle r when rectangle.getHeight() >10 & rectangle.getWidth()>10 -> System.out.println("Big rectangle");
            default -> System.out.println("Not a rectangle");
        }
    }

    public static void main(String[] args) {

        guardedPatternDemo("Hai");
        guardedPatternDemo("Hi Hello How are you");

        guardedPattern(new Rectangle(25,25));
    }
}
