package sharma;

import java.util.Arrays;
import java.util.Scanner;

public class MatrixRotation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        System.out.println("Enter the values of the " + n + " x " + n + " matrix: ");
        for (int i = 0; i < n; i++){
            for (int j = 0; j< n ; j++){
                mat[i][j] = sc.nextInt();
            }
        }
        for (int[] arr : mat){
            System.out.println(Arrays.toString(arr));
        }

        int[][] target = new int[n][n];
        System.out.println("Enter the values of the " + n + " x " + n + " target matrix: ");
        for (int i = 0; i < n; i++){
            for (int j = 0; j< n ; j++){
                target[i][j] = sc.nextInt();
            }
        }
        for (int[] arr : target){
            System.out.println(Arrays.toString(arr));
        }
        System.out.println(findRotation(mat, target));
    }
    public static boolean findRotation(int[][] mat, int[][] target) {

        for(int i=0; i<4; i++){
            if(isEqual(mat,target)) return true;
            mat = rotate(mat);
        }
        return false;

    }
    public static int[][] rotate(int[][] matrix){
        int m = matrix.length;

        int[][] check = new int[matrix[0].length][matrix.length];
        for (int i = 0; i < matrix[0].length ; i++){
            for (int j = 0; j < matrix.length ; j++){
                check[i][j] = matrix[j][i];
            }
        }

        for(int col_1 = 0 , col_2=m-1; col_1<m/2; col_1++,col_2--){
            for(int row= 0; row<m; row++){
                if(check[row][col_1] != check[row][col_2]){
                    int temp = check[row][col_1];
                    check[row][col_1] = check[row][col_2];
                    check[row][col_2] = temp;
                }
            }
        }
        return check;
    }

    public static boolean isEqual(int[][] m1 , int[][] m2){
        if(m1.length != m2.length) return false;
        if(m1[0].length != m2[0].length) return false;
        for(int row=0; row<m1.length; row++){
            for(int col = 0; col<m1[0].length; col++){
                if(m1[row][col] != m2[row][col]) return false;
            }
        }
        return true;
    }
}
