package sharma.recursion;

import java.util.Scanner;

public class Sum_Of_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(digit(n));
    }
    public static int digit(int n){
        if (n<1){
            return n;
        }
        return n%10 + digit(n/10);
    }

}
