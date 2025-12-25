package sharma.patterns;

import java.util.Scanner;

public class Pattern_35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length: ");
        int n = sc.nextInt();
        pattern35(n);
    }
    static void pattern35(int n){
        for (int row = 1; row <= n; row++){
            for (int col = 1; col <= row; col++){
                System.out.print(col);
            }
            for (int space = 0; space < (2*n) - (2*row); space++){
                System.out.print(" ");
            }
            for (int col = row; col >= 1; col--){
                    System.out.print(col);
            }
            System.out.println();
        }
    }
}
