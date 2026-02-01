package org.example;

public class User {

    String name;
    boolean active;

    User(String name, boolean active) {
        this.name = name;
        this.active = active;
    }

    public String getName() { return name; }
    public boolean isActive() { return active; }

}
