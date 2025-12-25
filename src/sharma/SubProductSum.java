package sharma;

import java.util.Scanner;

public class SubProductSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sum(num);
    }
    static void sum(int num){
        int sum = 0;
        int product = 1;
        while(num>0){
            int digit = num % 10;
            sum += digit;
            product *= digit;
            num /= 10;
        }
        int diff = product - sum;
        System.out.println(diff);
    }
}
