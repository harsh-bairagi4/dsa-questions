package sharma.strings;

import java.util.Scanner;

public class Largest_Odd_Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String num = sc.next();
        System.out.println(largestOddNumber(num));
    }
    public static String largestOddNumber(String num) {
        int i = num.length() - 1;
        while (i >= 0){
            int n = num.charAt(i) - '0';
            if(n % 2 != 0){
                return num.substring(0, i+1);
            }
            i--;
        }
        return "";
    }
}
