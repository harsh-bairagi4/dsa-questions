package sharma;

import java.util.Arrays;
import java.util.Scanner;

public class Largest_Perimeter_Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i <n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(largestPerimeter(arr));
    }
    public static int largestPerimeter(int[] nums){
        Arrays.sort(nums);

        int result = 0;
        for (int i = 0; i <= nums.length - 3; i++){
            int ans = 0;
            if (nums[i] + nums[i+1] > nums[i+2]){
                ans += nums[i] + nums[i+1] + nums[i+2];
            }
            if (ans > result){
                result = ans;
            }
        }
        return result;
    }
}
