package sharma.conditionals_loop;

import java.util.Scanner;

public class AreaOfTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base: ");
        float base = sc.nextFloat();
        System.out.print("Enter the height: ");
        float height = sc.nextFloat();
        float area = (base * height) / 2;
        System.out.println("The area is: "+ area);
    }
}
