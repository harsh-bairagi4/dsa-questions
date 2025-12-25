package sharma;

import java.util.Scanner;

public class SumOfNumFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many numbers sum you want: ");
        int num = sc.nextInt();
        System.out.println("The sum of first " + num + " natural numbers is : "+ sum(num));
    }
    static int sum(int num){
        int sum = 0;
        if(num<1){
            return -1;
        }
        for (int i = 1; i<= num; i++){
            sum += i;
        }
        return sum;
    }
}
