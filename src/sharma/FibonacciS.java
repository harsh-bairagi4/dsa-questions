package sharma;

import java.util.Scanner;

public class FibonacciS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1;i<10;i++){
            System.out.println(fibo(i));
        }
    }
    static int fibo(int num){
        int a = 0;
        int b = 1;
        if(num == 1){
            return a;
        }
        if(num == 2){
            return b;
        }
        while(num>2){
            int temp = b;
            b = a +b;
            a = temp;
            num--;
        }
        return b;
    }
}
