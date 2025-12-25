package sharma.recursion;

import java.util.Arrays;
import java.util.Scanner;

public class Max_Min_Value {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println("max: " + max(arr));
        System.out.println("min: " + min(arr));
    }
    public static int max(int[] arr){
        return helper(arr, 0, 0);
    }
    public static int helper(int[] arr, int i, int max){
        if(i == arr.length){
            return max;
        }
        if (max < arr[i]){
            max = arr[i];
            return helper(arr, ++i, max);
        }
        return helper(arr, ++i, max);

    }
    public static int min(int[] arr){
        return helper2(arr, 0, 0);
    }
    public static int helper2(int[] arr, int i, int min){
        if(i == arr.length){
            return min;
        }
        if (min > arr[i]){
            min = arr[i];
            return helper2(arr, ++i, min);
        }
        return helper2(arr, ++i, min);

    }


}
