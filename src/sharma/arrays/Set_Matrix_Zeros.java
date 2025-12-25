package sharma.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Set_Matrix_Zeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of m");
        int m = sc.nextInt();
        System.out.print("Enter the value of n");
        int n  = sc.nextInt();
        int[][] matrix = new int[m][n];
        for (int i = 0; i < m; i++){
            for (int j = 0 ; j < n; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        for (int[] arr : matrix){
            System.out.println(Arrays.toString(arr));
        }
        for (int[] arr : setZeroes(matrix)){
            System.out.println(Arrays.toString(arr));
        }

    }
    public static int[][] setZeroes(int[][] matrix) {

        return matrix;
    }
}
