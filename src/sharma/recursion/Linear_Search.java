package sharma.recursion;
import java.util.Arrays;
import java.util.Scanner;

public class Linear_Search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the target: ");
        int target = sc.nextInt();
        System.out.println(Arrays.toString(arr));
        System.out.println(linear_s(arr, 0 , target));
    }
    public static int linear_s(int[] arr, int i , int target){
        if (i == arr.length){
            return -1;
        }
        if (arr[i] == target){
            return i;
        }
        return linear_s(arr, ++i, target);
    }
}
