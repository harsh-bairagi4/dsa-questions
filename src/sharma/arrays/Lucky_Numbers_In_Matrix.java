package sharma.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Lucky_Numbers_In_Matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] matrix = new int[m][n];
        for (int i = 0; i < m; i++){
            for (int j = 0; j < n; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        for (int[] arr: matrix){
            System.out.println(Arrays.toString(arr));
        }
        System.out.println(luckyNumbers(matrix));
    }
    public static ArrayList<Integer> luckyNumbers(int[][] matrix) {
            ArrayList<Integer> ans = new ArrayList<>();

            for (int i = 0; i < matrix.length; i++){
                int min = Integer.MAX_VALUE;
                int max = Integer.MIN_VALUE;
                int minColIndex = -1;
                for (int j = 0; j < matrix[i].length; j++){
                    if (matrix[i][j] < min){
                        min = matrix[i][j];
                        minColIndex = j;
                    }
                }
                for (int z = 0; z < matrix.length; z++){
                    if(matrix[z][minColIndex] > max){
                        max = matrix[z][minColIndex];
                    }
                }
                if (min == max){
                    ans.add(min);
                }
            }
            return ans;
    }
}
