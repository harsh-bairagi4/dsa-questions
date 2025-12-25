package sharma;

import java.util.Scanner;
import java.lang.String;

public class DiscountOfProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the price of the product: ");
        double price = sc.nextDouble();
        System.out.print("How much discount you are getting: ");
        double discount = sc.nextDouble();
        double saving = (price/100)*discount;
        System.out.println("The amount of money you are saving is: "+ saving);
        System.out.println("The amount of money you will need to pay is: "+ (price-saving));


    }
}
