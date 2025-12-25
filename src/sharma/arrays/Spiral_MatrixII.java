package sharma.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Spiral_MatrixII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n");
        int n = sc.nextInt();

        for (int[] arr : generateMatrix(n)){
            System.out.println(Arrays.toString(arr));
        }
    }
    public static int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];
        int element = 1;
        int top = 0;
        int left = 0;
        int right = n-1;
        int bottom = n-1;
        while (top <= bottom && left <= right){
            for (int i = left; i <= right; i++){
                matrix[top][i] = element++;
            }
            top++;
            for (int i = top; i <= bottom; i++){
                matrix[i][right] = element++;
            }
            right--;
            if(top <= bottom){
                for (int i = right; i >= left; i--){
                    matrix[bottom][i] = element++;
                }
                bottom--;
            }
            if(left <= right){
                for (int i = bottom; i >= top; i--){
                    matrix[i][left] = element++;
                }
                left++;
            }
        }
        return matrix;
    }
}
