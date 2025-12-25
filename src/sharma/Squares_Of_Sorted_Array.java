package sharma;

import java.util.Arrays;
import java.util.Scanner;

public class Squares_Of_Sorted_Array {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        sortedSquares(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static int[] sortedSquares(int[] nums){
        for (int i = 0; i < nums.length; i++){

        }
        return nums;
    }
}
