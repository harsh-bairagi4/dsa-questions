package sharma.patterns;

import java.util.Scanner;

public class Pattern29 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length: ");
        int n = sc.nextInt();
        pattern29(n);
    }
    static void pattern29(int n){
        for (int row = 1; row < 2 * n; row++){
            int x = row >n? 2 * n - row: row;
            for (int col = 1; col<= x; col++){
                System.out.print("*");
            }
            for (int spaces = 1; spaces <= (2 * n) - (2*x); spaces++){
                System.out.print(" ");
            }
            for (int col = 1; col<= x; col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
