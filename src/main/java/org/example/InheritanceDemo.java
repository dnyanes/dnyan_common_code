package org.example;


import java.io.FileNotFoundException;

public class InheritanceDemo implements Idemo1{

    @Override
    public void printHello() throws FileNotFoundException {

    }

    @Override
    public void hello() throws Throwable {

    }
}
interface Idemo1{
    void printHello() throws Exception;
    void hello() throws Throwable;
}
