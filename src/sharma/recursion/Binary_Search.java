package sharma.recursion;

import java.util.Arrays;
import java.util.Scanner;

public class Binary_Search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(nums));
        System.out.println("Enter the target: ");
        int target = sc.nextInt();
        System.out.println(search(nums, target, 0, nums.length - 1));
    }
    public static int search(int[] nums, int target, int s , int e) {

        if(s>e){
            return -1;
        }
        int mid = s + (e-s)/2;

        if (target == nums[mid]){
            return mid;
        }
        if (target > nums[mid]){
            return search(nums, target, mid+1, e);
        }
        return search(nums, target, s, mid-1);
    }
}
