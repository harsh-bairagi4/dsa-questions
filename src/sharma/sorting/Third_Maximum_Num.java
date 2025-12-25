package sharma.sorting;

import java.util.Arrays;
import java.util.Scanner;

public class Third_Maximum_Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i <n; i++){
            nums[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(nums));
        System.out.println(thirdMax(nums));
    }
    public static int thirdMax(int[] nums){
        Arrays.sort(nums);
        int count = 1;
        for (int last = nums.length - 1; last >0; last--){

            if (nums[last-1] != nums[last]){
                count++;
            }
            if(count==3){
                return nums[last-1];
            }

        }
        return nums[nums.length-1];
    }

}
