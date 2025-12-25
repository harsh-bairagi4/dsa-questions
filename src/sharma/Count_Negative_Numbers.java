package sharma;

import java.util.Arrays;
import java.util.Scanner;

public class Count_Negative_Numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the rows: ");
        int m = sc.nextInt();
        System.out.print("Enter the length of the column: ");
        int n = sc.nextInt();
        int[][] grid = new int[m][n];
        for (int i = 0; i < m; i++){
            for (int j = 0; j<n; j++){
                grid[i][j] = sc.nextInt();
            }
        }
        for (int[] e : grid){
            System.out.println(Arrays.toString(e));
        }
        System.out.println(countNegatives(grid));
    }
    public static int countNegatives(int[][] grid) {
        int ans = 0;
        for (int i = 0; i < grid.length; i++){
            if(grid[i][0] < 0){
                ans += grid[i].length;
            }
            else{
                int s = 0;
                int e = grid[i].length - 1;
                while(s<=e){
                    int mid = s + (e-s)/2;
                    if (grid[i][mid] >= 0) {
                        s = mid + 1;
                    }
                    else{
                        e = mid -1;
                    }

                }
                ans += grid[i].length - s;
            }

        }
        return ans;
    }
}
