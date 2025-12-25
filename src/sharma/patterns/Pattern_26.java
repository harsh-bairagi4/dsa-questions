package sharma.patterns;

import java.util.Scanner;

public class Pattern_26 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        pattern26(n);
    }
    static void pattern26(int n){
        for (int i = 1; i <= n; i++){
            for (int j = 0; j <= n - i; j++){
                System.out.print(i);
            }
            System.out.println();
        }
    }

}
