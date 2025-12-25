package sharma;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string");
        String A = sc.next();
        String B = "";
        for (int i = A.length() - 1; i >= 0; i--){
            char word = A.charAt(i);
             B = B + word;
        }

        String ans = A.equals(B) ? "Yes" : "No";
        System.out.println(ans);
    }
}
