package sharma;

import java.util.Scanner;

public class TillTheSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("The sum of all the numbers is: "+ sum(sc));
    }
    static int sum(Scanner sc){
        int num = 1;
        int sum = 0;
        while (num != 0){
            System.out.print("Enter the number: ");
             num = sc.nextInt();
             sum += num;

        }
        return sum;

    }
}
