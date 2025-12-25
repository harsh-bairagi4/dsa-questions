package sharma.recursion;

import java.util.Scanner;

public class Consecutive_Duplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(s);
        System.out.println(consecutive(s));
    }
    public static String consecutive(String s){
       if (s.isEmpty() || s.length() == 1){
           return s;
       }
        if (s.charAt(0) == s.charAt(1)){
            return consecutive(s.substring(1));
        }
        return s.charAt(0) + consecutive(s.substring(1));

    }
}
