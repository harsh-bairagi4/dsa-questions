package sharma;

import java.util.Scanner;

public class InputNumFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to be checked: ");
        int n = sc.nextInt();
        factor(n);
    }
    static void factor(int n){
        int num = 1;
        while(num<=n){
            if (n%num==0){
                System.out.print(num +" ");
            }
            num++;
        }
        System.out.print("are the factors of "+ n);
    }
}
