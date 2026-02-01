package org.example.java17features;

public class HelpfulNPEExample {

    static class Address {
        String city;
    }

    static class Person {
        Address address;
    }

    public static void main(String[] args) {
        Person person = new Person(); // address is null by default
        System.out.println(person.address.city); // triggers NPE
    }
}
