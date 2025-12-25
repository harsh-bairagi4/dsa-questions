package sharma.conditionals_loop;

import java.util.Scanner;

public class TotalSAOfCube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the side of cube: ");
        double l = sc.nextDouble();
        double t = 6 * l * l;
        System.out.print("The total surface area of cube is: "+ t);
    }
}
