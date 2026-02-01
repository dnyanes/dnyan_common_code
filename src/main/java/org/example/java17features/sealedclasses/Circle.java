package org.example.java17features.sealedclasses;

public final class Circle extends Shape {

    private int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    public int getRadius() {
        return radius;
    }

    @Override
    public void calculateArea() {
        System.out.println("calculate area of Circle : "+radius * radius);
    }
}
