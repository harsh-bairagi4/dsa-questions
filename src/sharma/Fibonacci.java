package sharma;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the num");
        int n = sc.nextInt();
        for (int num = 1; num< n; num++){
            System.out.print(fibo(num) + " ");
        }

    }
    static int fibo(int num){
        int a = 0;
        int b = 1;
        if(num == 1){
            return a;
        }
        if (num == 2){
            return b;
        }
        while (num > 2){
            int temp = b;
             b = a + b;
             a = temp;
             num--;
        }
        return b;
    }
}
