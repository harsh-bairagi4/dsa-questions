package sharma;

import java.util.Scanner;

public class HCFNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();
        System.out.println(hcf(num1, num2));
    }
    static int hcf(int num1, int num2){
        int hcf = (num1 < num2) ? num1 : num2;
        while(true){
            if(num1%hcf == 0 && num2%hcf == 0){
                return hcf;
            }
            hcf--;
        }
    }
}
