package sharma;

import java.util.Scanner;

public class EndNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number: ");
        int n = input.nextInt();

        System.out.println("All the numbers which ends with " + n + " are: ");
        for (int i = 1; i <= 100; i++) {
            if (i % 10 == n) {
                System.out.println(i);
            }
        }
    }
}
