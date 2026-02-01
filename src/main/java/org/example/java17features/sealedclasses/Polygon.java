package org.example.java17features.sealedclasses;

public abstract sealed class Polygon extends Shape permits Pentagon{
    @Override
    public void calculateArea() {
        System.out.println("calculate area of Pentagon");
    }
}
