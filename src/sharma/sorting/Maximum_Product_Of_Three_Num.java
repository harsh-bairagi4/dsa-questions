package sharma.sorting;

import java.util.Arrays;
import java.util.Scanner;

public class Maximum_Product_Of_Three_Num {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(maximumProduct(arr));
    }
    public static int maximumProduct(int[] nums){
        Arrays.sort(nums);

        int n = nums.length;

        return Math.max(nums[n - 1] * nums[n - 2] * nums[n - 3],
                nums[0] * nums[1] * nums[n - 1]);
    }
}
