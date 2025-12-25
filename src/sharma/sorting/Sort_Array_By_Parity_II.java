package sharma.sorting;

import java.util.Arrays;
import java.util.Scanner;

public class Sort_Array_By_Parity_II {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array nums: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i <n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(sortArrayByParityII(arr)));
    }
    public static int[] sortArrayByParityII(int[] nums) {
        for (int i = 0; i < nums.length ; i++){
            if ((nums[i] % 2 == 0 && i % 2 != 0) || (nums[i] % 2 != 0 && i % 2 == 0)){
                int temp = nums[i];
                nums[i] = nums[i+1];
                nums[i+1] = temp;
            }
        }
        return nums;
    }
}
