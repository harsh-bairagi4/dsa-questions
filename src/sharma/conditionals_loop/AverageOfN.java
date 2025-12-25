package sharma.conditionals_loop;

import java.util.Scanner;

public class AverageOfN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many numbers you want: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 0; i< n;i++){
            int num = sc.nextInt();
            sum += num;
        }
        System.out.print("The average of above " +n+ " numbers is: " + sum/n);
    }
}
