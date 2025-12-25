package sharma;

import java.util.Arrays;
import java.util.Scanner;

public class MaximumRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0 ; i< n ; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.print("Enter the value of k: ");
        int k = sc.nextInt();
        System.out.println(Arrays.toString(max(arr, k)));
    }
    public static int[] max(int[]arr, int k){
        int[] ans = new int[arr.length - k + 1];

        for (int i = 0; i <= arr.length - k ; i++){
            int max = arr[i];
            for (int j = i + 1; j < k+i; j++){
                if (arr[j] > max){
                    max = arr[j];
                }
            }
            ans[i] = max;
        }


        return ans;
    }
}
