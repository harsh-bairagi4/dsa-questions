package sharma;

import java.util.Scanner;

public class TillTheMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sum(sc);
    }
    static void sum(Scanner sc){
        int largest = Integer.MIN_VALUE;
        int number;

        do {
            System.out.println("Enter a number: ");
            number = sc.nextInt();

            if (number > largest) {
                largest = number;
            }
        } while (number != 0);

        System.out.println("The largest number is: " + largest);
    }
}
