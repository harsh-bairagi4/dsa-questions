package sharma.conditionals_loop;

import java.util.Scanner;

public class PerimeterOfEquilateralT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of the Equilateral Triangle: ");
        double a = sc.nextDouble();
        System.out.println("The perimeter of equilateral triangle: "+ 3*a);
    }
}
