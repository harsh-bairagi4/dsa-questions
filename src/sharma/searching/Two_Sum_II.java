package sharma.searching;

import java.util.Arrays;
import java.util.Scanner;

public class Two_Sum_II {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println("Enter the target: ");
        int target = sc.nextInt();
        System.out.println(Arrays.toString(twoSum(arr, target)));
    }
    public static int[] twoSum(int[] numbers, int target) {
        int start = 0;
        int end = numbers.length - 1;
        while (start<= end){
            int mid = start + (end - start)/2;
            if(numbers[mid] > target){
                end = mid - 1;
            }
            else{
                if (numbers[start] + numbers[end] == target){
                    return new int[]{start, end};
                }
                if(numbers[start] + numbers[end] > target){
                    end = mid;
                }
                else{
                    start = mid;
                }
            }
        }
        return new int[]{-1, -1};
    }
}
