package sharma;

import java.util.Scanner;

public class Table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();
        for (int i = 1; i <= 10; i++){
            System.out.println(num + " * " + i + " = " + num*i);
        }
        System.out.println("Enter the second number");
        int num2 = sc.nextInt();
        int i = 1;
        while (i <= 10){
            System.out.println(num2 + " * " + i + " = " + num2*i);
            i++;
        }
    }
}
