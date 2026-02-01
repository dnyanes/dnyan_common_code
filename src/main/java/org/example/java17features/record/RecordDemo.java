package org.example.java17features.record;

public record RecordDemo(String name, String email) {

    // static method
    public static String getNameUpper(String name){

        return name.toUpperCase();
    }

    // instance method
    public String getNameLower(){
        return this.name().toLowerCase();
    }
}
