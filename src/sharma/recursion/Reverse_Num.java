package sharma.recursion;

import java.util.Scanner;

public class Reverse_Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(reverseNum(n));

    }
    public static int reverseNum(int n){
       return helper(n, (int)Math.log10(n));
    }
    public static int helper(int n, int c){
        if (n%10 == n){
            return n;
        }
        return n%10 * (int)Math.pow(10, c) + helper(n/10, --c);

    }
}
