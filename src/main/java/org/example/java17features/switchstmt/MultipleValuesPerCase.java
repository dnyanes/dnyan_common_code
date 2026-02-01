package org.example.java17features.switchstmt;

public class MultipleValuesPerCase {

    public static void getDayTypeBeforeJava17(String day){
        switch (day){
            case "MONDAY" :
            case "TUESDAY" :
            case "WEDNESDAY" :
            case "THURSDAY" :
            case "FRIDAY" :
                System.out.println("Weekdays");
                break;
            case "SATURDAY" :
            case "SUNDAY" :
                System.out.println("weekend");
                break;
            default:
                System.out.println("Invalid day");
                break;
        }
    }
    public static void getDayTypeAfterJava17(String day){
        switch (day){
            case "MONDAY","TUESDAY","WEDNESDAY","THURSDAY","FRIDAY" ->
                System.out.println("Weekdays");
            case "SATURDAY","SUNDAY" ->
                System.out.println("weekend");
            default ->
                System.out.println("Invalid day");
        }
    }

    public static void main(String[] args) {
        getDayTypeBeforeJava17("SATURDAY");
        getDayTypeAfterJava17("SUNDAY");
    }
}
