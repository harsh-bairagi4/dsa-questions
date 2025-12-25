package sharma;

import java.util.Scanner;

public class PalindromeFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int num = sc.nextInt();
//        System.out.println(palindrome(num));
        for (int i = 100; i<1000; i++){
            if(palindrome(i)){
                System.out.print(i + " ");
            }
        }
    }
    static boolean palindrome(int num){
        int original = num;
        int ans = 0;
        while (num>0){
            int n = num%10;
            ans += n*n*n;
            num /= 10;
        }
            return original == ans;
    }
}
