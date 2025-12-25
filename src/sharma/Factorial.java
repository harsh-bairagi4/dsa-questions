package sharma;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print("The factorial of "+ n + " is " + factorial(n));
    }
    static int factorial(int n){
        int ans = 1;
        do{
            ans = ans * n;
            n--;
        }while(n!= 1);
        return ans;
    }
}
