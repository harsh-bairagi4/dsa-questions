package sharma;

import java.util.Scanner;

public class ArmstrongNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to be checked: ");
        int num = sc.nextInt();
        System.out.println(isArmstrong(num));
        for (int i= 100; i < 1000; i++) {
            if(isArmstrong(i)) {
                System.out.print(i + " ");
            }
        }
    }
    static boolean isArmstrong(int num){
        int original = num;
        int sum = 0;
        while(num > 0){
            int n = num%10;
            sum += n*n*n;
            num /= 10;
        }
        return original==sum;
    }
}
