package sharma.recursion;

import java.util.Scanner;

public class Power_Of_Four {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(isPowerOfFour(n));
    }

    public static boolean isPowerOfFour(int n) {
        return helper(n, 0);
    }
    public static boolean helper(int n, int c){
        if (Math.pow(4, c) > n){
            return false;
        }
        if (Math.pow(4, c) == n){
            return true;
        }
        return helper(n, ++c);
    }
}
