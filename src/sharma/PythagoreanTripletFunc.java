package sharma;

import java.util.Scanner;

public class PythagoreanTripletFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of hypotenuse: ");
        int h = sc.nextInt();
        System.out.print("Enter the length of base: ");
        int b = sc.nextInt();
        System.out.print("Enter the length of side: ");
        int s = sc.nextInt();
        isTriplet(h, b, s);
    }
    static void isTriplet(int h, int b, int s){
        if((h*h) == (b*b)+(s*s)){
            System.out.println("It is a pythagorean triplet");
        }
        else {
            System.out.println("It is not a pythagorean triplet");
        }
    }
}
