package sharma;

import java.util.Arrays;
import java.util.Scanner;

public class Counting_Bits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        System.out.println(Arrays.toString(countBits(n)));
    }
    public static int[] countBits(int n) {
        int[] arr = new int[n+1];
        for (int i = n; i>= 0; i--){
            arr[i]= hammingWeight(i);
        }
        return arr;
    }
    public static int hammingWeight(int n) {
        int count = 0;

        while(n!=0){
            if((n & 1) == 1){
                count++;
            }
            n= n>>1;
        }
        return count;
    }
}
