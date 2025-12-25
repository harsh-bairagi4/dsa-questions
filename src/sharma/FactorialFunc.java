package sharma;

import java.util.Scanner;

public class FactorialFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        System.out.println(factorial(num));
    }
    static int factorial(int num){
        int ans = 1;
        while (num>0){
            ans *= num;
            num--;
        }
        return ans;
    }
}
