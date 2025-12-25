package sharma;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first numbeer");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number");
        int num2 = sc.nextInt();
        System.out.println(sum(num1, num2));
    }
    static int sum(int num1, int num2){
        return num1 + num2;
    }
}
