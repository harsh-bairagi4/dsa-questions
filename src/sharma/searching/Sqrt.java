package sharma.searching;

import java.util.Scanner;

public class Sqrt {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(mySqrt(n));

    }
    public static int mySqrt(int x) {
        int start = 0;
        int end = x;

        while(start<=end){
            int mid = start + (end - start)/2;
            long ans = (long)mid * mid;
            if (x == ans){
                return mid;
            }
            if(ans < x){
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return end;

    }
}
