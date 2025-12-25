package sharma.arrays;
import java.util.Arrays;
import java.util.Scanner;

public class MaximumPopulationYear {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int r = sc.nextInt();
        System.out.println("Enter the number of columns: ");
        int c = sc.nextInt();
        int[][] arr = new int[r][c];
        for (int i = 0; i < r; i++){
            for (int j = 0; j<c; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        for (int[] a : arr){
            System.out.println(Arrays.toString(a));
        }
        System.out.println(maximumPopulation(arr));
    }
    public static int maximumPopulation(int[][] logs) {

                int[] population = new int[101]; // 1950 to 2050 -> 101 years

                // Step 1: Difference Array
                for (int[] log : logs) {
                    int birth = log[0] - 1950;  // Convert year to index
                    int death = log[1] - 1950;
                    population[birth] += 1;  // Birth year -> +1
                    population[death] -= 1;  // Death year -> -1
                }

                // Step 2: Prefix Sum to Find Max Population Year
                int maxYear = 1950, maxPopulation = 0, currentPopulation = 0;
                for (int year = 0; year < 101; year++) {
                    currentPopulation += population[year];
                    if (currentPopulation > maxPopulation) {
                        maxPopulation = currentPopulation;
                        maxYear = 1950 + year;  // Convert index back to year
                    }
                }

                return maxYear;
    }
}
