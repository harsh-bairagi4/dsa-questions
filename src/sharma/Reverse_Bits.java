package sharma;

import java.util.Scanner;

public class Reverse_Bits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(n);
        System.out.println(reverseBits(n));
    }
    public static int reverseBits(int n) {
        return Integer.reverse(n);
    }
}
