package sharma;

import java.util.Scanner;

public class ProductFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter the second number: ");
        double num2 = sc.nextDouble();
        System.out.println(sum(num1, num2));
    }
    static double sum(double num1, double num2){
        return num1*num2;
    }
}
