package org.example.java17features.sealedclasses;

public abstract sealed class Shape permits Circle, Polygon, Rectangle, Square {

    public abstract void calculateArea();

    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(6, 3);
        Shape square = new Square(5);
        Polygon pentagon = new Pentagon();

        circle.calculateArea();
        rectangle.calculateArea();
        square.calculateArea();
        pentagon.calculateArea();
    }
}
