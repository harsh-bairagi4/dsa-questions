package sharma.strings;

import java.util.Scanner;

public class Binary_String_One_Segment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.next();
        System.out.println(s);
        System.out.println(checkOnesSegment(s));
    }
    public static boolean checkOnesSegment(String s) {
       return !s.contains("01");
    }
}
