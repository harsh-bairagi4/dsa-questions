package sharma.sorting;

import java.util.Arrays;
import java.util.Scanner;

public class Assign_Cookies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the greed factor array: ");
        int n = sc.nextInt();
        int[] g = new int[n];
        for (int i = 0; i <n; i++){
            g[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(g));
        System.out.println("Enter the size of the array s : ");
        int m = sc.nextInt();
        int[] s = new int[m];
        for (int j = 0; j < m; j++){
            s[j] = sc.nextInt();
        }
        System.out.println(Arrays.toString(s));
        System.out.println(findContentChildren(g, s));
    }
    public static int findContentChildren(int[] g, int[] s) {

        Arrays.sort(g);
        Arrays.sort(s);
        int count = 0;
        int i = 0;
        int j = 0;
        while(i < s.length && j < g.length){

            if(s[i]>=g[j]){
                j++;
                count++;
            }
            i++;
        }
        return count;
    }
}
