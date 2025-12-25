package sharma;

import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principal");
        double p = sc.nextDouble();
        System.out.println("Enter the annual interest rate");
        double r = sc.nextDouble();
        System.out.println("Enter the number of years");
        int t = sc.nextInt();
        double amount = p * Math.pow(1+(r/100), t);
        double compound = amount - p;
        System.out.println("The compound interest is: "+ compound);
    }
}
