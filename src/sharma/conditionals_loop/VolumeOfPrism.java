package sharma.conditionals_loop;
import java.util.Scanner;
public class VolumeOfPrism {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the height of Prism: ");
        double h = sc.nextDouble();
        System.out.print("Enter the base of Prism: ");
        double b = sc.nextDouble();
        System.out.print("The volume of prism is: "+ b * h);
        sc.close();

    }
}
