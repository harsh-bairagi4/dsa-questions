package sharma;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Intersection_Arrays {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the first array: ");
        int n = sc.nextInt();
        int[] nums1 = new int[n];
        for (int i = 0; i <n ; i++){
            nums1[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(nums1));

        System.out.print("Enter the length of the second array: ");
        int m = sc.nextInt();
        int[] nums2 = new int[m];
        for (int i = 0; i < m; i++){
            nums2[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(nums2));
        System.out.println(Arrays.toString(intersection(nums1, nums2)));
    }
    public static int[] intersection(int[] nums1, int[] nums2) {

        int n=nums1.length;
        int m=nums2.length;
        ArrayList<Integer> res= new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if (nums1[i] == nums2[j] && !res.contains(nums1[i])) {
                    res.add(nums1[i]);
                    break;
                }
            }
        }
        int arr[]= new int[res.size()];
        for(int i=0;i<res.size();i++){
            arr[i]=res.get(i);
        }
        return arr;
    }
}
