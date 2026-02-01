package org.example.java17features.switchstmt;

public class FirstSwitchDemo {

    public static void beforeJava17SwitchStatement(int num){

        String result;

        switch (num){
            case 1:
                result = "One";
                break;
            case 2:
                result = "Two";
                break;
            case 3:
                result = "Three";
                break;
            default:
                result = "unknown";
                break;
        }
        System.out.println("before java 17 :"+result);
    }

    public static void java17SwitchStatement(int num){

        String result = switch (num) {
            case 1 -> "One";
            case 2 -> "Two";
            case 3 -> "Three";
            default -> "unknown";
        };

        System.out.println("java 17 :"+result);
    }

    public static void main(String[] args) {
        beforeJava17SwitchStatement(5);
        java17SwitchStatement(5);
    }
}
