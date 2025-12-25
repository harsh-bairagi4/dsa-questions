package sharma.sorting;

import java.util.Arrays;
import java.util.Scanner;

public class Sort_Array_By_Parity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(nums));
        System.out.println(Arrays.toString(sortArrayByParity(nums)));
    }
    public static int[] sortArrayByParity(int[] nums){
        Arrays.sort(nums);//You can even do it without sorting
        int i = 0;
        int j = 0;
        while(j < nums.length){
            if (nums[j] % 2 == 0){
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;

                i++;
            }
            j++;
        }
        return nums;
    }
}
