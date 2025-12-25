package sharma;

import java.util.Scanner;

public class LcmHcf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the num1");
        int num1 = sc.nextInt();
        System.out.println("Enter the num2");
        int num2 = sc.nextInt();
        int ans = lcm(num1, num2);
        System.out.println("The lcm is : " + ans);
        hcf(num1, num2);
    }
    static int lcm(int num1, int num2){
        int lcm = (num1 > num2) ? num1 : num2;
        while(true) {
            if (lcm % num1 == 0 && lcm % num2 == 0) {
                return lcm;
            }
            lcm++;
        }
    }
    static void hcf(int num1, int num2){
        int lcm = lcm(num1, num2);
        int hcf = (num1 * num2)/ lcm ;
        System.out.println("The hcf is : " + hcf);
    }

}
