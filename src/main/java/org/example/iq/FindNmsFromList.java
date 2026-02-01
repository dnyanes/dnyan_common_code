package org.example.iq;

import java.util.Arrays;
import java.util.List;

public class FindNmsFromList {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("ABC","123", "XZ", "45","PQR");

        /*List<Integer> nums = list.stream()
                .filter(FindNmsFromList::isNumber)
                .mapToInt(Integer::valueOf)
                .mapToObj(val -> (Integer) val)
                .toList();*/
        List<Integer> nums = list.stream()
                //.filter(str -> str.matches("[0-9]+"))
                .filter(str -> str.matches("\\d+"))
                .map(Integer::valueOf)
                .toList();

        System.out.println(nums);
    }

    private static boolean isNumber(String str) {
        /*try{
            Integer number = Integer.parseInt(str);
            return true;
        }catch (NumberFormatException ex){
            return false;
        }*/

        return str.matches("[0-9]+");

        //return true;
    }
}
