package sharma.searching;

import java.util.Scanner;

public class Valid_Perfect_Square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        System.out.println(isPerfectSquare(num));
    }
    public static boolean isPerfectSquare(int num) {
        long start = 1;
        long end = num;
        while(start<=end){
            long mid = start + (end-start)/2;
            if(mid*mid == num){
                return true;
            }
            if(mid * mid > num){
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
        return false;
    }
}
