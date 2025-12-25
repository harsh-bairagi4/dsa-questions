package sharma;

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your previous month reading: ");
        double p = sc.nextInt();
        System.out.print("Enter your current month reading: ");
        double c = sc.nextInt();
        if(c>p){
            System.out.print("Enter the tariff rate: ");
            double t = sc.nextInt();
            double bill = (c - p)* t;
            System.out.println("Your electricity bill is: Rs"+ bill);
        }
        else {
            System.out.println("This cannot happen");
        }

    }
}
