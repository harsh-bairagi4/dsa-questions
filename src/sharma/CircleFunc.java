package sharma;

import java.util.Scanner;

public class CircleFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius: ");
        int r = sc.nextInt();
        circle(r);
    }
    static void circle(int r){
        System.out.printf("The circumference of circle is: %.2f \n",
                2 * Math.PI * r);

        System.out.printf("The area of circle is: %.2f" , Math.PI * r * r);
    }
}
