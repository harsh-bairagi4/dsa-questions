package sharma;

import java.util.Scanner;

public class SumOfNNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many numbers you want: ");
        int numbs = sc.nextInt();
        int[] arr = new int[numbs];
        int sum = 0;
        for (int i = 0; i < numbs; i++){
            System.out.println("Enter the number "+ (i+1) +" :");
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        System.out.println("The sum of numbers is : "+ sum);
    }
}
