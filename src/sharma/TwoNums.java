package sharma;

import java.util.Scanner;

public class TwoNums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number");
        int num2 = sc.nextInt();
        System.out.print("The largest number is: ");
        System.out.println(max(num1, num2));
        System.out.println(Math.max(num1, num2));

    }
    static int max(int num1,int num2){
       return num1>num2 ? num1 : num2;
    }
}
