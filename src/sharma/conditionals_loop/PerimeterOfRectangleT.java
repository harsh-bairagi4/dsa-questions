package sharma.conditionals_loop;
import java.util.Scanner;
public class PerimeterOfRectangleT {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of rectangle: ");
        double length = sc.nextDouble();
        System.out.print("Enter the breadth of rectangle: ");
        double breadth = sc.nextDouble();
        double area = 2 * (length + breadth);
        System.out.print("The Perimeter of Rectange: "+ area);
    }
}
