package org.example.java17features.sealedclasses;

public final class Square extends Shape {

    private int side;

    public Square(int side) {
        this.side = side;
    }

    public int getSide() {
        return side;
    }

    @Override
    public void calculateArea() {
        System.out.println("calculate area of Square :"+side * side);
    }
}
