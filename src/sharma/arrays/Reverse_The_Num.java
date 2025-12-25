package sharma.arrays;

import java.util.Scanner;

public class Reverse_The_Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int num1 = sc.nextInt();
        int ans = 0;
        while(num1 > 0){
            int rem = num1 % 10;
            ans = ans * 10 + rem;
            num1 /= 10;
        }
        System.out.println(ans);

    }
}
