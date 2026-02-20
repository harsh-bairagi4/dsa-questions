package sharma;

import java.util.Arrays;
import java.util.Scanner;

public class Unique_Int {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        System.out.println(Arrays.toString(sumZero(n)));
    }
    public static int[] sumZero(int n) {
        int[] sumArr = new int[n];
        int num = 1;
        for(int i=0; i<n; i++){

            sumArr[i++] = -1*(num);
            sumArr[i] = num++;
        }
        return sumArr;
    }
}
