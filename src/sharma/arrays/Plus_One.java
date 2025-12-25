package sharma.arrays;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Plus_One {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(plusOne(arr)));

    }
    public static int[] plusOne(int[] digits) {
       for (int i = digits.length - 1; i >= 0;  i--){
           if(digits[i] < 9){
               digits[i]++;
               return digits;
           }
           digits[i] = 0;
       }

       digits = new int[digits.length + 1];
       digits[0] = 1;
       return digits;
    }
}
