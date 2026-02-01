package org.example.java17features;

public class Grape {

    private String color;
    private Integer noOfPits;

    public Grape(String color, Integer noOfPits) {
        this.color = color;
        this.noOfPits = noOfPits;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getNoOfPits() {
        return noOfPits;
    }

    public void setNoOfPits(Integer noOfPits) {
        this.noOfPits = noOfPits;
    }
}
