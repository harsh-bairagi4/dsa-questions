package sharma.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Find_Minimum_Rotated_Sorted {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(findMin(arr));
    }
    public static int findMin(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            if(nums[i] > nums[i+1]){
                return nums[i+1];
            }
        }
        return nums[0];
    }
    public static int findMin2(int[] nums){
        int s = 0;
        int e = nums.length - 1;
        int mid;
        while(s < e){
            mid = s + (e-s)/2;
            if(nums[mid] > nums[e]){
                s = mid + 1;
            }
            else{
                e = mid;
            }
        }
        return nums[e];
    }
}
