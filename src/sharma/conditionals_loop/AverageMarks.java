package sharma.conditionals_loop;

import java.util.Scanner;

public class AverageMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of subjects: ");
        int sub = sc.nextInt();
        int[] arr= new int[sub];
        double sum = 0;
        for (int i = 0; i< arr.length;i++){
            System.out.print("Enter the marks for subject "+ (i+1)+ ": ");
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        System.out.println("The average of marks is: "+ sum/sub);
    }
}
