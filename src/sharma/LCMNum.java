package sharma;

import java.util.Scanner;

public class LCMNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();
        System.out.println(lcm(num1, num2));
    }
    static int lcm(int num1, int num2){
        int lcm = (num1 > num2) ? num1 : num2;
        while(true){
            if(lcm % num1 == 0 && lcm % num2 == 0){
                return lcm;
            }
            lcm++;
        }
    }
}
