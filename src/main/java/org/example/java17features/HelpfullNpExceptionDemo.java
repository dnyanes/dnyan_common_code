package org.example.java17features;

import java.awt.*;
import java.util.HashMap;

public class HelpfullNpExceptionDemo {

    public static void main(String[] args) {

        HashMap<String, Grape> grapes = new HashMap<>();

        grapes.put("grape1", new Grape("Blue", 2));

        grapes.put("grape2", new Grape("White", 4));

        grapes.put("grape3", null);

        var color = grapes.get("grape3").getColor();

        System.out.println("color is :"+color);

    }
}
