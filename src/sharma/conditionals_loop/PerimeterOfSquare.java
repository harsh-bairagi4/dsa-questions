package sharma.conditionals_loop;
import java.util.Scanner;
public class PerimeterOfSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of the square");
        double a = sc.nextDouble();
        System.out.println("The Perimeter of square is: "+ a*a);
    }
}
