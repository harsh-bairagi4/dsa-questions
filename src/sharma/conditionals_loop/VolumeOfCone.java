package sharma.conditionals_loop;

import java.util.Scanner;

public class VolumeOfCone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the height of cone: ");
        double h = sc.nextDouble();
        System.out.println("Enter the radius of cone: ");
        double r = sc.nextDouble();
        double volume = (double) 1 /3*h*Math.PI*r*r;
        System.out.println("The volume of cone: "+ volume);
    }
}
