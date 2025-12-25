package sharma;

import java.util.Scanner;

public class PrimeRangeFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();
        for(int i = num1; i <= num2; i++){
            if(prime(i)){
                System.out.print(i + " ");
            }
        }

    }
    static boolean prime(int n){
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
