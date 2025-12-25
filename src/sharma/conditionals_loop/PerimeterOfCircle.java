package sharma.conditionals_loop;

import java.util.Scanner;

public class PerimeterOfCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the side");
        double side = sc.nextDouble();
        double p = 2 * Math.PI * side;
        System.out.println("The perimeter of circle is: "+ p);
    }
}
