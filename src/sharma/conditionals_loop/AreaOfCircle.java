package sharma.conditionals_loop;

import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of circle");
        double r = sc.nextFloat();
        double area = Math.PI * r * r;
        System.out.println("The area is: " + area);
        sc.close();


    }
}
