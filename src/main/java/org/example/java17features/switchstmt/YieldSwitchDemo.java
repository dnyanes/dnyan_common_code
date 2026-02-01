package org.example.java17features.switchstmt;

public class YieldSwitchDemo {

    public static void getMonthLength(String month){

        int result = switch (month){
            case "JANUARY","JUNE","JULY" -> 3;
            case "MARCH","MAY" -> {
                int length = month.length();
                yield  length * 2;
            }
            default -> 0;
        };
        System.out.println("end result :"+result);
    }

    public static void main(String[] args) {
        getMonthLength("JUNE"); // 3

        getMonthLength("MARCH"); // 10
    }
}
