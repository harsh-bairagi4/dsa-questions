package sharma;

import java.util.Scanner;

public class EvenOddFunc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(check(num));
    }
    static String check(int num){
        return num%2==0?"Even":"Odd";
    }
}
