package sharma.recursion;

import java.util.Scanner;

public class Power_Of_Two {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(isPowerOfTwo(n));
    }
    public static boolean isPowerOfTwo(int n) {
        return helper(n, 0);
    }
    public static boolean helper(int n, int p){
        if (Math.pow(2, p) > n){
            return false;
        }
        if (Math.pow(2, p) == n){
            return true;
        }
        return helper(n, ++p);
    }
}
