package sharma.conditionals_loop;

import java.util.Scanner;

public class BattingAvg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many innings the player have played: ");
        int innings = sc.nextInt();
        int sum = 0;
        for(int i = 1; i<=innings;i++){
            System.out.println("Runs scored in "+ i +" innings");
            int score = sc.nextInt();
            sum += score;
        }
        System.out.println("The batting average of the player is: "+ sum/innings);


    }
}
