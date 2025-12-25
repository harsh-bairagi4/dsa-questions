package sharma;

import java.util.Scanner;

public class VoteFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age: ");
        int age = sc.nextInt();
        System.out.println(vote(age));
    }
    static String vote(int age){
        return age>=18?"You are eligible to vote":"You are not eligible to vote";
    }
}
