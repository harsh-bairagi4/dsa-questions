package sharma;

import java.util.Scanner;

public class Number_Of_One_Bits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(hammingWeight(n));
    }
    public static int hammingWeight(int n) {
        int count = 0;

        while(n!=0){
            if((n & 1) == 1){
                count++;
            }
            n= n>>1;
        }
        return count;
    }
}
