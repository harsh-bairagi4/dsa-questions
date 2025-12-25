package sharma;

import java.util.Scanner;

public class PalindromeNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to checked: ");
        int num = sc.nextInt();
        System.out.println(palindrome(num));
    }
   static boolean palindrome(int num){
        int original = num;
        int res = 0;
        while(num>0){
            int rem = (num%10);
            res = res * 10 + rem;
            num /= 10;
        }
        return original==res;
   }
}
