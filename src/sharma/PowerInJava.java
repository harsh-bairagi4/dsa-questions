package sharma;

import java.util.Scanner;

public class PowerInJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        System.out.print("Enter the power: ");
        int pow = sc.nextInt();
        int value = (int) Math.pow(num, pow);
        System.out.println(num + " to the power "+pow +" is " + value);
    }
}
