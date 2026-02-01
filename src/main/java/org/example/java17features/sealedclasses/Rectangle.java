package org.example.java17features.sealedclasses;

public final class Rectangle extends Shape {

    private int width;
    private int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public void calculateArea() {
        System.out.println("calculate area of Rectangle :"+width*height);
    }
}
