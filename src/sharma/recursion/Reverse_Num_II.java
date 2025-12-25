package sharma.recursion;

import java.util.Scanner;

public class Reverse_Num_II {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(sum);
        revNum(n);
        System.out.println(sum);
    }
    static int sum = 0;

    public static void revNum(int n){
        if (n == 0){
            return;
        }
        int rem = n % 10;
        sum = sum * 10 + rem;
        revNum(n/10);
    }

}

