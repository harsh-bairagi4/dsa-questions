package sharma.recursion;

import java.util.Scanner;

public class Print_Num_Without_Loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        print(n);
    }
    public static void print(int num){
        if (num == 1){
            System.out.print(num + " ");
            return;
        }
        print(num - 1);
        System.out.print(num + " ");
    }
}
