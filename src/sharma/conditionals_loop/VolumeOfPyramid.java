package sharma.conditionals_loop;
import java.util.Scanner;
public class VolumeOfPyramid {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base length: ");
        double l = sc.nextDouble();
        System.out.print("Enter the base width: ");
        double w = sc.nextDouble();
        System.out.print("Enter the pyramid height: ");
        double h = sc.nextDouble();
        double area = (l*w*h)/3;
        System.out.println("The volume of pyramid is: "+ area);
    }
}
