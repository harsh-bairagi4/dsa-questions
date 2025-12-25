package sharma;

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the year");
        int year = in.nextInt();
        System.out.println(isLeap(year));
    }
    static boolean isLeap(int year){
        if(year % 100 == 0) {
            return year % 400 == 0;
        }
        else{
            return year % 4 == 0;
        }
    }
}
