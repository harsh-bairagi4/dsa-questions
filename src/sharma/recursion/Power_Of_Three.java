package sharma.recursion;

import java.util.Scanner;

public class Power_Of_Three {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(isPowerOfThree(n));

    }

    public static boolean isPowerOfThree(int n) {
        return helper(n, 0);
    }
    public static boolean helper(int n, int c){
        if (Math.pow(3, c) > n){
            return false;
        }
        if (Math.pow(3, c) == n){
            return true;
        }
        return helper(n, ++c);
    }
}
