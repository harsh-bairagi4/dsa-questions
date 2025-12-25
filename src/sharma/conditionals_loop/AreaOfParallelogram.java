package sharma.conditionals_loop;

import java.util.Scanner;

public class AreaOfParallelogram {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the base of Parallelogram");
        double base = sc.nextDouble();
        System.out.println("Enter the height of Parallelogram");
        double height = sc.nextDouble();
        double area = base * height;
        System.out.println("The area of Parallelogram is: " + area);
    }
}
