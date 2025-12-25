package sharma.sorting;

import java.util.Arrays;
import java.util.Scanner;

public class Merge_Sorted_Array {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of m: ");
        int m = sc.nextInt();
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int[] nums1 = new int[m+n];
        int[] nums2 = new int[n];

        for (int i = 0; i<nums1.length; i++){
            nums1[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(nums1));

        for (int i = 0; i < n; i++){
            nums2[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(nums2));
        merge(nums1, m, nums2, n);
        System.out.println(Arrays.toString(nums1));
    }
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i =0 ;
        int j = 0;
        while(i<nums1.length && j < nums2.length){
            if (nums1[i] == 0){
                nums1[i] = nums2[j];
                j++;
            }
            i++;
        }
        Arrays.sort(nums1);


    }
}
