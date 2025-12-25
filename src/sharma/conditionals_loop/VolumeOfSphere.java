package sharma.conditionals_loop;

import java.util.Scanner;

public class VolumeOfSphere {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of sphere: ");
        double r = sc.nextDouble();
        double v = (4.0/3.0)*(Math.PI)*Math.pow(r,3);
        System.out.println("The volume of sphere is: "+ v);

    }
}
