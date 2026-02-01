package org.example.stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Customer {

    private final Integer id;
    private final String name;
    private final String gender;
    private final Double balance;
    private final Integer age;
    private final String city;

    public Customer(Integer id, String name, String gender, Double balance, Integer age, String city) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.balance = balance;
        this.age = age;
        this.city = city;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public Double getBalance() {
        return balance;
    }

    public Integer getAge() {
        return age;
    }

    public String getCity() {
        return city;
    }

    public static void main(String[] args) {
        //sorting on balance by desc
        // age-20-40
        // first 50 customer from list
        //how many customer belong to city
        //return Map key is city

        List<Customer> customers = Arrays.asList(
                new Customer(1, "Amit", "Male", 25000.50, 30, "Pune"),
                new Customer(2, "Sneha", "Female", 32000.75, 17, "Mumbai"),
                new Customer(3, "Rajesh", "Male", 15000.00, 35, "Delhi"),
                new Customer(4, "Priya", "Female", 45000.20, 19, "Bangalore"),
                new Customer(5, "Vikram", "Male", 18000.90, 40, "Hyderabad"),
                new Customer(6, "Neha", "Female", 22000.10, 32, "Chennai"),
                new Customer(7, "Suresh", "Male", 50000.00, 45, "Kolkata"),
                new Customer(8, "Anjali", "Female", 27000.30, 18, "Pune"),
                new Customer(9, "Karan", "Male", 35000.80, 33, "Ahmedabad"),
                new Customer(10, "Meera", "Female", 41000.60, 31, "Jaipur")
        );

        Map<String, Long> customerPerCity = customers
                .stream()
                .filter(customer -> customer.getAge() >= 20 && customer.getAge() <= 40)
                .sorted(Comparator.comparingDouble(Customer::getBalance).reversed())
                .limit(5)
                .collect(Collectors.groupingBy(Customer::getCity, LinkedHashMap::new, Collectors.counting()));
        System.out.println("Customer per city :"+customerPerCity);

        // Customer per city :{Chennai22000.1=1, Jaipur41000.6=1, Delhi15000.0=1, Ahmedabad35000.8=1, Hyderabad18000.9=1}
        // Customer per city :{Ahmedabad=1, Delhi=1, Chennai=1, Jaipur=1, Hyderabad=1}
    }
}
