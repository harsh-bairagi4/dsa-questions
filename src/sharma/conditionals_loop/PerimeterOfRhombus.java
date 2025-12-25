package sharma.conditionals_loop;
import java.util.Scanner;
public class PerimeterOfRhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the side of rhombus: ");
        double a = sc.nextDouble();
        System.out.println("Perimeter of rhombus is: "+ 4*a);
    }
}
