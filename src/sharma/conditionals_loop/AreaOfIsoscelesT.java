package sharma.conditionals_loop;
import java.util.Scanner;

public class AreaOfIsoscelesT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base of the isosceles triangle: ");
        double a = sc.nextDouble();
        System.out.println("Enter the height of the isosceles triangle: ");
        double b = sc.nextDouble();
        double area = 0.5 * a * b;
        System.out.println("The area of the isosceles triangle is: " + area);

    }
}
