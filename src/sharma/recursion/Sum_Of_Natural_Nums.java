package sharma.recursion;

import java.util.Scanner;

public class Sum_Of_Natural_Nums {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(natural_sum(n));
    }
    public static int natural_sum(int n){
        if (n==0){
            return 0;
        }
        return natural_sum(n-1) + n;
    }
}
