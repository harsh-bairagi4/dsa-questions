package sharma;

import java.util.Scanner;

public class Arranging_Coins {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of coins: ");
        int n = sc.nextInt();
        System.out.println(arrangeCoins(n));
    }
    public static int arrangeCoins(int n) {
        int i = 0;
        while (n > 0 && n > i) {
            i++;
            n = n - i;
        }
        return i;
    }
}
