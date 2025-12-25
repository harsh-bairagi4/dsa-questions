package sharma.recursion;

import java.util.Arrays;
import java.util.Scanner;

public class Check_If_Arr_Is_Sorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n ; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(is_Sorted(arr, 0));
    }
    public static boolean is_Sorted(int[] arr, int i){
        if (arr.length - 1 == i){
            return true;
        }
        if (arr[i]<arr[i+1]){
            return is_Sorted(arr, ++i);
        }
        return false;
    }
}
